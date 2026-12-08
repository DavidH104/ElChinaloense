package com.example.elchinaloense.data.local

object DatosInicialesSeed {

    fun obtenerUsuariosIniciales(): List<UsuarioEntity> = listOf(
        UsuarioEntity(
            nombre = "Administrador",
            correo = "admin@admin.com",
            password = "admin123",
            rol = "admin"
        ),
        UsuarioEntity(
            nombre = "Daniel",
            correo = "daniel@test.com",
            password = "1234",
            rol = "cliente"
        ),
        UsuarioEntity(
            nombre = "Emilio",
            correo = "emi007@gmail.com",
            password = "Duki1234",
            rol = "cliente"
        ),
        UsuarioEntity(
            nombre = "Ricky",
            correo = "rickybobby@gmail.com",
            password = "ricky007",
            rol = "cliente"
        ),
        UsuarioEntity(
            nombre = "David",
            correo = "daviddejesushh@gmail.com",
            password = "ElDavinchis",
            rol = "cliente"
        )
    )

    fun obtenerPlatillosIniciales(): List<PlatilloEntity> = listOf(
        PlatilloEntity(
            nombre = "Especial Chinaloense",
            categoria = "Especialidades",
            precio = 276.0,
            descripcion = "Aguachile de camarón cocido, camarón crudo, pulpo, pepino, cebolla morada con salsa de chiltepín y balas de plata"
        ),
        PlatilloEntity(
            nombre = "Chicharrón de Atún",
            categoria = "Especialidades",
            precio = 268.0,
            descripcion = "Atún rebosado montado sobre un guacamole con pico de gallo"
        ),
        PlatilloEntity(
            nombre = "Malibú",
            categoria = "Especialidades",
            precio = 256.0,
            descripcion = "Aguachile de camarón cocido, camarón crudo, atún crudo, cebolla, pepino y mango con salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Torre de Mariscos",
            categoria = "Especialidades",
            precio = 228.0,
            descripcion = "Ceviche de sierra, camarón cocido, camarón crudo, atún y pulpo con salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Sashimi de Atún",
            categoria = "Especialidades",
            precio = 186.0,
            descripcion = "Atún crudo rebanado salseado al estilo baja"
        ),
        PlatilloEntity(
            nombre = "Toritos de Camarón",
            categoria = "Especialidades",
            precio = 178.0,
            descripcion = "Chile caribe relleno de camarón frito y salseado"
        ),
        PlatilloEntity(
            nombre = "Hamburguesa de Camarón",
            categoria = "Especialidades",
            precio = 110.0,
            descripcion = "Hamburguesa de camarón con queso y ensalada fresca acompañada con papas a la francesa"
        ),
        PlatilloEntity(
            nombre = "Bala de Pata",
            categoria = "Especialidades",
            precio = 35.0,
            descripcion = "Shot con pepino, ostión, limón con salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Aguachile Negro de Mariscos",
            categoria = "Aguachiles",
            precio = 284.0,
            descripcion = "Camarón crudo, camarón cocido, pulpo y ostión con pepino y cebolla morada"
        ),
        PlatilloEntity(
            nombre = "Aguachile Negro Camarón y Pulpo (Orden)",
            categoria = "Aguachiles",
            precio = 236.0,
            descripcion = "Camarón crudo, pulpo, pepino y cebolla morada con salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Aguachile Negro de Camarón (Orden)",
            categoria = "Aguachiles",
            precio = 198.0,
            descripcion = "Camarón crudo con pepino, cebolla morada y salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Aguachile Negro Camarón y Pulpo (Tostada)",
            categoria = "Aguachiles",
            precio = 128.0,
            descripcion = "Camarón crudo, pulpo, pepino y cebolla morada con salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Aguachile Verde",
            categoria = "Aguachiles",
            precio = 120.0,
            descripcion = "Camarón fresco curtido en limón con pepino, cebolla morada y salsa verde de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Aguachile Negro de Camarón (Tostada)",
            categoria = "Aguachiles",
            precio = 109.0,
            descripcion = "Versión individual servida sobre tostada crujiente con camarón fresco y salsa picante."
        ),
        PlatilloEntity(
            nombre = "Sopa de Mariscos",
            categoria = "Sopas",
            precio = 194.0,
            descripcion = "Camarón, filete de dorado, pulpo, ostión, tomate, cebolla, zanahoria y caldo de camarón"
        ),
        PlatilloEntity(
            nombre = "Sopa de Camarón",
            categoria = "Sopas",
            precio = 184.0,
            descripcion = "Camarón, tomate, cebolla, zanahoria y caldo de camarón con chiltepín"
        ),
        PlatilloEntity(
            nombre = "Sopa de Filete",
            categoria = "Sopas",
            precio = 184.0,
            descripcion = "Filete de dorado con tomate, cebolla, zanahoria y caldo de camarón"
        ),
        PlatilloEntity(
            nombre = "Cóctel Camarón y Pulpo (Grande)",
            categoria = "Cócteles",
            precio = 198.0,
            descripcion = "Camarón cocido y pulpo con pepino, tomate y cebolla morada"
        ),
        PlatilloEntity(
            nombre = "Vuelve a la Vida (Grande)",
            categoria = "Cócteles",
            precio = 188.0,
            descripcion = "Camarón, pulpo y ostión con pepino, tomate y cebolla"
        ),
        PlatilloEntity(
            nombre = "Cóctel de Camarón (Grande)",
            categoria = "Cócteles",
            precio = 178.0,
            descripcion = "Camarón cocido con pepino, tomate, cebolla morada y salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Cóctel Camarón y Pulpo (Mediano)",
            categoria = "Cócteles",
            precio = 178.0,
            descripcion = "Camarón cocido y pulpo con pepino, tomate y cebolla morada"
        ),
        PlatilloEntity(
            nombre = "Vuelve a la Vida (Mediano)",
            categoria = "Cócteles",
            precio = 174.0,
            descripcion = "Camarón, pulpo y ostión con pepino, tomate y cebolla"
        ),
        PlatilloEntity(
            nombre = "Cóctel de Camarón (Mediano)",
            categoria = "Cócteles",
            precio = 164.0,
            descripcion = "Camarón cocido con pepino, tomate, cebolla morada y salsa de chiltepín"
        ),
        PlatilloEntity(
            nombre = "Ceviche de Pulpo (Orden)",
            categoria = "Ceviches",
            precio = 216.0,
            descripcion = "Pulpo suave y bien cocido, mezclado con vegetales frescos y marinado con limón, ofreciendo una textura firme y un sabor intenso del mar."
        ),
        PlatilloEntity(
            nombre = "Ceviche Mitotero (Orden)",
            categoria = "Ceviches",
            precio = 194.0,
            descripcion = "Combinación de camarón crudo, camarón cocido y pulpo, mezclados con vegetales frescos, ideal para quienes buscan variedad de sabores marinos en un solo platillo."
        ),
        PlatilloEntity(
            nombre = "Ceviche de Camarón (Orden)",
            categoria = "Ceviches",
            precio = 184.0,
            descripcion = "Camarón fresco marinado en jugo de limón con pepino, tomate y cebolla, preparado con salsa de chiltepín que aporta un toque picante y refrescante."
        ),
        PlatilloEntity(
            nombre = "Ceviche de Pescado (Orden)",
            categoria = "Ceviches",
            precio = 184.0,
            descripcion = "Filete de dorado marinado en limón con vegetales frescos, ofreciendo un sabor ligero, fresco y equilibrado."
        ),
        PlatilloEntity(
            nombre = "Ceviche de Pulpo (Tostada)",
            categoria = "Ceviches",
            precio = 108.0,
            descripcion = "Pulpo suave y bien cocido, mezclado con vegetales frescos y marinado con limón, ofreciendo una textura firme y un sabor intenso del mar."
        ),
        PlatilloEntity(
            nombre = "Ceviche Mitotero (Tostada)",
            categoria = "Ceviches",
            precio = 98.0,
            descripcion = "Combinación de camarón crudo, camarón cocido y pulpo, mezclados con vegetales frescos, ideal para quienes buscan variedad de sabores marinos en un solo platillo."
        ),
        PlatilloEntity(
            nombre = "Ceviche de Camarón (Tostada)",
            categoria = "Ceviches",
            precio = 94.0,
            descripcion = "Camarón fresco marinado en jugo de limón con pepino, tomate y cebolla, preparado con salsa de chiltepín que aporta un toque picante y refrescante."
        ),
        PlatilloEntity(
            nombre = "Ceviche de Pescado (Tostada)",
            categoria = "Ceviches",
            precio = 94.0,
            descripcion = "Filete de dorado marinado en limón con vegetales frescos, ofreciendo un sabor ligero, fresco y equilibrado."
        ),
        PlatilloEntity(
            nombre = "Filete Zarandeado",
            categoria = "Pescado al gusto",
            precio = 194.0,
            descripcion = "Filete de dorado preparado al estilo zarandeado, sazonado y cocinado a la plancha con cebolla tatemada, aportando un sabor ahumado característico."
        ),
        PlatilloEntity(
            nombre = "Filete Empanizado",
            categoria = "Pescado al gusto",
            precio = 179.0,
            descripcion = "Filete de dorado empanizado acompañado de arroz y papas a la francesa"
        ),
        PlatilloEntity(
            nombre = "Filete al Mojo de Ajo",
            categoria = "Pescado al gusto",
            precio = 179.0,
            descripcion = "Filete de dorado (mahi mahi) en aceites de ajo, especias, arroz y papas a la francesa"
        ),
        PlatilloEntity(
            nombre = "Filete a la Plancha",
            categoria = "Pescado al gusto",
            precio = 179.0,
            descripcion = "Filete a la plancha acompañado con arroz y papas a la francesa"
        ),
        PlatilloEntity(
            nombre = "Camarones Zarandeados",
            categoria = "Camarones al gusto",
            precio = 223.0,
            descripcion = "Camarones cocinados a la plancha con técnica zarandeada y cebolla tatemada, con un sabor ahumado y especiado característico."
        ),
        PlatilloEntity(
            nombre = "Camarones al Mojo de Ajo",
            categoria = "Camarones al gusto",
            precio = 208.0,
            descripcion = "Camarones cocinados en aceite con ajo y especias, con un sabor intenso, aromático y tradicional."
        ),
        PlatilloEntity(
            nombre = "Camarón al Coco",
            categoria = "Camarones al gusto",
            precio = 208.0,
            descripcion = "Camarones empanizados con coco, servidos sobre queso crema y acompañados con salsa de mango habanero, combinando sabores dulces y picantes."
        ),
        PlatilloEntity(
            nombre = "Camarones Empanizados",
            categoria = "Camarones al gusto",
            precio = 208.0,
            descripcion = "Camarones empanizados estilo japonés, crujientes por fuera y suaves por dentro, ideales para disfrutar con aderezo."
        ),
        PlatilloEntity(
            nombre = "Gobernador (Orden)",
            categoria = "Tacos",
            precio = 188.0,
            descripcion = "Camarones sazonados y salteados con queso fundido, servidos en tortilla caliente, creando una combinación cremosa e intensa."
        ),
        PlatilloEntity(
            nombre = "Marlin (Orden)",
            categoria = "Tacos",
            precio = 188.0,
            descripcion = "Marlín guisado con tomate, cebolla y cilantro, acompañado de queso y salsa de la casa, con un sabor ahumado característico."
        ),
        PlatilloEntity(
            nombre = "Capeado de Camarón (Orden)",
            categoria = "Tacos",
            precio = 168.0,
            descripcion = "Camarones capeados con una capa crujiente, acompañados de ensalada fresca de col y zanahoria, logrando una combinación de texturas y sabores."
        ),
        PlatilloEntity(
            nombre = "Capeado de Pescado (Orden)",
            categoria = "Tacos",
            precio = 168.0,
            descripcion = "Filete de pescado capeado con textura crujiente, acompañado de ensalada fresca que aporta un equilibrio perfecto entre sabor y frescura."
        ),
        PlatilloEntity(
            nombre = "Gobernador (Taco)",
            categoria = "Tacos",
            precio = 58.0,
            descripcion = "Camarones sazonados y salteados con queso fundido, servidos en tortilla caliente, creando una combinación cremosa e intensa."
        ),
        PlatilloEntity(
            nombre = "Marlin (Taco)",
            categoria = "Tacos",
            precio = 58.0,
            descripcion = "Marlín guisado con tomate, cebolla y cilantro, acompañado de queso y salsa de la casa, con un sabor ahumado característico."
        ),
        PlatilloEntity(
            nombre = "Capeado de Camarón (Taco)",
            categoria = "Tacos",
            precio = 52.0,
            descripcion = "Camarones capeados con una capa crujiente, acompañados de ensalada fresca de col y zanahoria, logrando una combinación de texturas y sabores."
        ),
        PlatilloEntity(
            nombre = "Capeado de Pescado (Taco)",
            categoria = "Tacos",
            precio = 52.0,
            descripcion = "Filete de pescado capeado con textura crujiente, acompañado de ensalada fresca que aporta un equilibrio perfecto entre sabor y frescura."
        ),
        PlatilloEntity(
            nombre = "Agua Fresca de Temporada",
            categoria = "Bebidas",
            precio = 55.0,
            descripcion = "Bebida natural elaborada con frutas de temporada, preparada diariamente para ofrecer frescura y variedad de sabores. (Depende la temporada)"
        ),
        PlatilloEntity(
            nombre = "Naranjada",
            categoria = "Bebidas",
            precio = 35.0,
            descripcion = "Bebida natural preparada con jugo de naranja fresco, con un sabor dulce y refrescante, perfecta para cualquier comida."
        ),
        PlatilloEntity(
            nombre = "Limonada",
            categoria = "Bebidas",
            precio = 35.0,
            descripcion = "Bebida refrescante preparada con jugo natural de limón, con un balance perfecto entre acidez y dulzura, ideal para acompañar mariscos."
        ),
        PlatilloEntity(
            nombre = "Refresco",
            categoria = "Bebidas",
            precio = 30.0,
            descripcion = "Refresco frío a elegir: Coca-Cola, Fanta, Sprite, Mundet o Fresca."
        )
    )
}