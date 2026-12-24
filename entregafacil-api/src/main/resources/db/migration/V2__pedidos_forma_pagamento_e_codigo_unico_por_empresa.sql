ALTER TABLE pedidos ADD COLUMN forma_pagamento VARCHAR(30) NOT NULL;
ALTER TABLE pedidos DROP CONSTRAINT IF EXISTS pedidos_codigo_key;
ALTER TABLE pedidos ADD CONSTRAINT uk_pedidos_empresa_codigo UNIQUE (empresa_id, codigo);