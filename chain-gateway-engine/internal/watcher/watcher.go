// Package watcher follows each chain's latest blocks and detects transfers
// that touch watched addresses.
//
// Planned responsibilities:
//   - poll or subscribe for new block heads per chain
//   - fetch logs/transactions and match them against watched addresses
//   - persist blocks, transfers and the scan cursor in one transaction
//   - detect reorgs and roll back orphaned blocks
//   - promote blocks through tentative -> safe -> final
package watcher

import (
	"context"
	"log"
)

type Watcher struct{}

func New() *Watcher { return &Watcher{} }

// Run blocks until ctx is cancelled.
func (w *Watcher) Run(ctx context.Context) error {
	log.Println("watcher started (no-op)")
	<-ctx.Done()
	log.Println("watcher stopped")
	return nil
}
