package main

import (
	"context"
	"log"
	"os/signal"
	"syscall"

	"golang.org/x/sync/errgroup"

	"github.com/cucheka/chain-gateway-engine/database"
	"github.com/cucheka/chain-gateway-engine/internal/addresses"
	"github.com/cucheka/chain-gateway-engine/internal/config"
	"github.com/cucheka/chain-gateway-engine/internal/httpserver"
	"github.com/cucheka/chain-gateway-engine/internal/sender"
	"github.com/cucheka/chain-gateway-engine/internal/watcher"
)

func main() {
	if err := run(); err != nil {
		log.Fatal(err)
	}
}

func run() error {
	cfg, err := config.Load()
	if err != nil {
		return err
	}

	if err := database.Migrate(cfg.DatabaseDSN); err != nil {
		return err
	}
	log.Println("migrations applied")

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
	defer stop()

	// If any component fails, the group's context is cancelled and the
	// others shut down too.
	g, ctx := errgroup.WithContext(ctx)
	g.Go(func() error { return httpserver.New(cfg.HTTPAddr, addresses.NewHandler()).Run(ctx) })
	g.Go(func() error { return watcher.New().Run(ctx) })
	g.Go(func() error { return sender.New().Run(ctx) })

	return g.Wait()
}
