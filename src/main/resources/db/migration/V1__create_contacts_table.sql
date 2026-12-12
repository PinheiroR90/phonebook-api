
CREATE TABLE tb_contacts (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    email VARCHAR(255),

    phone VARCHAR(30) NOT NULL,

    CONSTRAINT uk_contacts_email UNIQUE (email)
);