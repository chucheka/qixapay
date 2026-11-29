# ---- build stage ----
FROM golang:1.27.3-alpine AS build
WORKDIR /src

COPY go.mod go.sum ./
RUN go mod download

COPY . .
RUN CGO_ENABLED=0 GOOS=linux go build -trimpath -ldflags="-s -w" -o /out/chain-gateway-engine .

# ---- runtime stage ----
FROM alpine:3.22
RUN apk add --no-cache ca-certificates && adduser -D -u 10001 app
WORKDIR /app

COPY --from=build /out/chain-gateway-engine ./chain-gateway-engine
# main.go loads migrations from ./database/migrations relative to the working directory
COPY database/migrations ./database/migrations

USER app
ENTRYPOINT ["./chain-gateway-engine"]
