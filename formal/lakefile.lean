import Lake
open Lake DSL

package vistaAkkaFormal where
  leanOptions := #[
    ⟨`autoImplicit, false⟩
  ]

@[default_target]
lean_lib VistaAkkaSafety where
  roots := #[`VistaAkkaSafety]
