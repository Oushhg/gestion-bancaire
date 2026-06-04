/*
  # Banking Management Schema

  ## Tables

  ### 1. users
  Stores registered user accounts for authentication.
  - id: UUID primary key
  - username: unique username
  - email: unique email address
  - password: bcrypt-hashed password
  - role: user role (USER or ADMIN)
  - created_at: registration timestamp

  ### 2. accounts
  Stores bank accounts linked to users.
  - id: UUID primary key
  - account_number: unique 10-digit account number
  - user_id: foreign key to users
  - balance: current account balance (default 0)
  - created_at: account creation timestamp

  ### 3. transactions
  Records every deposit and withdrawal per account.
  - id: UUID primary key
  - account_id: foreign key to accounts
  - type: DEPOSIT or WITHDRAWAL
  - amount: transaction amount (positive)
  - description: optional note
  - balance_after: account balance after transaction
  - created_at: transaction timestamp

  ## Security
  - RLS enabled on all tables
  - Service role used by Spring Boot backend (bypasses RLS for application logic)
  - Application enforces all business rules at the service layer
*/

CREATE TABLE IF NOT EXISTS users (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  username VARCHAR(50) UNIQUE NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(10) NOT NULL DEFAULT 'USER',
  created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS accounts (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  account_number VARCHAR(20) UNIQUE NOT NULL,
  user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
  balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
  created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS transactions (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  account_id UUID NOT NULL REFERENCES accounts(id) ON DELETE CASCADE,
  type VARCHAR(20) NOT NULL,
  amount DECIMAL(15, 2) NOT NULL,
  description VARCHAR(255),
  balance_after DECIMAL(15, 2) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_accounts_user_id ON accounts(user_id);
CREATE INDEX IF NOT EXISTS idx_transactions_account_id ON transactions(account_id);
CREATE INDEX IF NOT EXISTS idx_transactions_created_at ON transactions(created_at DESC);

ALTER TABLE users ENABLE ROW LEVEL SECURITY;
ALTER TABLE accounts ENABLE ROW LEVEL SECURITY;
ALTER TABLE transactions ENABLE ROW LEVEL SECURITY;

CREATE POLICY "Service role full access users"
  ON users FOR SELECT
  TO service_role
  USING (true);

CREATE POLICY "Service role insert users"
  ON users FOR INSERT
  TO service_role
  WITH CHECK (true);

CREATE POLICY "Service role update users"
  ON users FOR UPDATE
  TO service_role
  USING (true)
  WITH CHECK (true);

CREATE POLICY "Service role full access accounts"
  ON accounts FOR SELECT
  TO service_role
  USING (true);

CREATE POLICY "Service role insert accounts"
  ON accounts FOR INSERT
  TO service_role
  WITH CHECK (true);

CREATE POLICY "Service role update accounts"
  ON accounts FOR UPDATE
  TO service_role
  USING (true)
  WITH CHECK (true);

CREATE POLICY "Service role full access transactions"
  ON transactions FOR SELECT
  TO service_role
  USING (true);

CREATE POLICY "Service role insert transactions"
  ON transactions FOR INSERT
  TO service_role
  WITH CHECK (true);
