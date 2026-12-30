INSERT INTO passeio (titulo, descricao, destino, data, preco)
VALUES
    (
        'Praias de Maceió',
        'Passeio rápido pela orla da cidade, conhecendo as praias de Jaraguá, Pajuçara, Ponta Verde e Cruz das Almas.',
        'Maceió - AL',
        '2026-12-12',
        150.00
    ),
    (
        'Rota dos Milagres',
        'Dia completo pelo litoral norte alagoano, com paradas em praias tranquilas e piscinas naturais de águas cristalinas.',
        'São Miguel dos Milagres - AL',
        '2026-12-14',
        400.00
    ),
    (
        'Dunas de Marapé',
        'Passeio até a cidade de Jequiá da Praia a 65 km de Maceió para o encontro do rio Jequiá com o mar.',
        'Jequiá da Praia - AL',
        '2026-12-16',
        250.00
    ),
    (
        'Piscinas Naturais de Maragogi',
        'Navegação de catamarã até as Galés de Maragogi na maré baixa, com tempo livre para mergulho e snorkel.',
        'Maragogi - AL',
        '2027-01-10',
        320.00
    ),
    (
        'Praia do Gunga',
        'Saída pela manhã rumo ao litoral sul, com vista do mirante dos coqueirais e opção de passeio de buggy pelas falésias.',
        'Roteiro - AL',
        '2027-01-18',
        180.00
    ),
    (
        'Cânion do Xingó',
        'Viagem ao sertão alagoano para passeio de catamarã pelo rio São Francisco entre os paredões rochosos.',
        'Piranhas - AL',
        '2027-01-25',
        450.00
    );

INSERT INTO foto (url, legenda, ordem, passeio_id)
VALUES
    (
        'https://picsum.photos/seed/maceio-jaragua/800/600',
        'Vista da orla de Jaraguá no início da manhã',
        1,
        (SELECT id FROM passeio WHERE titulo = 'Praias de Maceió')
    ),
    (
        'https://picsum.photos/seed/maceio-pajucara/800/600',
        'Jangadas na praia de Pajuçara',
        2,
        (SELECT id FROM passeio WHERE titulo = 'Praias de Maceió')
    ),
    (
        'https://picsum.photos/seed/maceio-ponta-verde/800/600',
        'Coqueiros e mar calmo em Ponta Verde',
        3,
        (SELECT id FROM passeio WHERE titulo = 'Praias de Maceió')
    ),
    (
        'https://picsum.photos/seed/maceio-cruz-almas/800/600',
        'Fim de tarde na praia de Cruz das Almas',
        4,
        (SELECT id FROM passeio WHERE titulo = 'Praias de Maceió')
    ),
    (
        'https://picsum.photos/seed/milagres-praia/800/600',
        'Faixa de areia tranquila em São Miguel dos Milagres',
        1,
        (SELECT id FROM passeio WHERE titulo = 'Rota dos Milagres')
    ),
    (
        'https://picsum.photos/seed/milagres-piscinas/800/600',
        'Piscinas naturais na maré baixa',
        2,
        (SELECT id FROM passeio WHERE titulo = 'Rota dos Milagres')
    ),
    (
        'https://picsum.photos/seed/milagres-jangada/800/600',
        'Passeio de jangada pelo recife',
        3,
        (SELECT id FROM passeio WHERE titulo = 'Rota dos Milagres')
    ),
    (
        'https://picsum.photos/seed/marape-encontro/800/600',
        'Encontro do rio Jequiá com o mar',
        1,
        (SELECT id FROM passeio WHERE titulo = 'Dunas de Marapé')
    ),
    (
        'https://picsum.photos/seed/marape-dunas/800/600',
        'Vista das dunas e falésias ao redor',
        2,
        (SELECT id FROM passeio WHERE titulo = 'Dunas de Marapé')
    ),
    (
        'https://picsum.photos/seed/marape-barco/800/600',
        'Travessia de barco até a praia de Marapé',
        3,
        (SELECT id FROM passeio WHERE titulo = 'Dunas de Marapé')
    );
