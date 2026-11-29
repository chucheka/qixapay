// Package config loads service configuration from the environment.
package config

import (
	"fmt"
	"os"
)

type Config struct {
	DatabaseDSN string
	HTTPAddr    string
}

func Load() (Config, error) {
	cfg := Config{
		DatabaseDSN: os.Getenv("DATABASE_DSN"),
		HTTPAddr:    getenv("HTTP_ADDR", ":8080"),
	}
	if cfg.DatabaseDSN == "" {
		return Config{}, fmt.Errorf("DATABASE_DSN environment variable not set")
	}
	return cfg, nil
}

func getenv(key, fallback string) string {
	if v := os.Getenv(key); v != "" {
		return v
	}
	return fallback
}
