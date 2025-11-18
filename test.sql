select
    *
from
    (
        select
            account_name,
            balance,
            bank_id,
            trans_id,
            amount,
            status,
            payment_at,
            account_number
        from
            (
                select
                    trans_id,
                    amount,
                    status,
                    payment_at,
                    account_account_number
                from
                    transaction
                    join account_transactions on transaction.trans_id = account_transactions.transactions_trans_id
            ) as a
            join account as b on a.account_account_number = b.account_number
    ) as a
    join bank as b on a.bank_id = b.bank_id;