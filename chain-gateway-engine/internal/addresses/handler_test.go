package addresses

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

func TestCreateAddress(t *testing.T) {
	mux := http.NewServeMux()
	NewHandler().Register(mux)

	tests := []struct {
		name       string
		method     string
		body       string
		wantStatus int
		wantBody   string
	}{
		{
			name:       "echoes valid request",
			method:     http.MethodPost,
			body:       `{"request_id":"deposit-address:ACCOUNT_ID:31337","chain_id":31337}`,
			wantStatus: http.StatusOK,
			wantBody:   `{"request_id":"deposit-address:ACCOUNT_ID:31337","chain_id":31337}`,
		},
		{name: "malformed json", method: http.MethodPost, body: `{`, wantStatus: http.StatusBadRequest},
		{name: "unknown field", method: http.MethodPost, body: `{"request_id":"x","chain_id":1,"foo":1}`, wantStatus: http.StatusBadRequest},
		{name: "missing request_id", method: http.MethodPost, body: `{"chain_id":1}`, wantStatus: http.StatusBadRequest},
		{name: "missing chain_id", method: http.MethodPost, body: `{"request_id":"x"}`, wantStatus: http.StatusBadRequest},
		{name: "wrong method", method: http.MethodGet, wantStatus: http.StatusMethodNotAllowed},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			req := httptest.NewRequest(tc.method, "/internal/v1/addresses", strings.NewReader(tc.body))
			rec := httptest.NewRecorder()
			mux.ServeHTTP(rec, req)

			if rec.Code != tc.wantStatus {
				t.Fatalf("status = %d, want %d (body: %s)", rec.Code, tc.wantStatus, rec.Body)
			}
			if tc.wantBody != "" && strings.TrimSpace(rec.Body.String()) != tc.wantBody {
				t.Fatalf("body = %s, want %s", rec.Body, tc.wantBody)
			}
		})
	}
}
