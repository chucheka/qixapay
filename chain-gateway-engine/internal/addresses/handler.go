// Package addresses exposes the internal API other QixaPay services use to
// register addresses with the chain gateway.
package addresses

import (
	"encoding/json"
	"net/http"
)

type CreateAddressRequest struct {
	RequestID string `json:"request_id"`
	ChainID   int64  `json:"chain_id"`
}

type Handler struct{}

func NewHandler() *Handler { return &Handler{} }

func (h *Handler) Register(mux *http.ServeMux) {
	mux.HandleFunc("POST /internal/v1/addresses", h.create)
}

// create currently echoes the request back. Address derivation and
// persistence will replace the echo.
func (h *Handler) create(w http.ResponseWriter, r *http.Request) {
	var req CreateAddressRequest
	dec := json.NewDecoder(http.MaxBytesReader(w, r.Body, 1<<20))
	dec.DisallowUnknownFields()
	if err := dec.Decode(&req); err != nil {
		writeError(w, http.StatusBadRequest, "invalid JSON body: "+err.Error())
		return
	}
	if req.RequestID == "" {
		writeError(w, http.StatusBadRequest, "request_id is required")
		return
	}
	if req.ChainID <= 0 {
		writeError(w, http.StatusBadRequest, "chain_id must be a positive integer")
		return
	}

	writeJSON(w, http.StatusOK, req)
}

func writeJSON(w http.ResponseWriter, status int, v any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)
	_ = json.NewEncoder(w).Encode(v)
}

func writeError(w http.ResponseWriter, status int, msg string) {
	writeJSON(w, status, map[string]string{"error": msg})
}
