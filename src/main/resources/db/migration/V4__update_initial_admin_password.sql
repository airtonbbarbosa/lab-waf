UPDATE users
SET
    password_hash = '$2b$10$ED64BDh5Ax9191glbjz3dO7ka98gxlgluk7W9BesAAnbX/Qph4.MO',
    updated_at = CURRENT_TIMESTAMP
WHERE username = 'admin';