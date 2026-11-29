// Package sender builds, signs and broadcasts outbound on-chain transfers.
//
// Planned responsibilities:
//   - accept payout requests idempotently
//   - manage nonces per hot wallet
//   - estimate fees, sign via KMS and broadcast
//   - track transactions to confirmation and bump or replace stuck ones
package sender

import (
	"context"
	"log"
)

type Sender struct{}

func New() *Sender { return &Sender{} }

// Run blocks until ctx is cancelled.
func (s *Sender) Run(ctx context.Context) error {
	log.Println("sender started (no-op)")
	<-ctx.Done()
	log.Println("sender stopped")
	return nil
}
