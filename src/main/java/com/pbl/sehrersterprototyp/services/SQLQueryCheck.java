package com.pbl.sehrersterprototyp.services;

import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class SQLQueryCheck {

    private final HashSet<String> sqlQueries;

    public SQLQueryCheck(){
        sqlQueries = new HashSet<>();
        String keywords = "SELECT,FROM,WHERE,GROUP BY,HAVING,ORDER BY,DISTINCT,JOIN,INNER JOIN,LEFT JOIN,RIGHT JOIN,FULL JOIN,ON,IN,BETWEEN,LIKE,IS NULL,INSERT INTO,UPDATE,SET,DELETE,TRUNCATE,REPLACE,CREATE TABLE,ALTER TABLE,DROP TABLE,CREATE INDEX,DROP INDEX,CREATE DATABASE,DROP DATABASE,PRIMARY KEY,FOREIGN KEY,UNIQUE,NOT NULL,CHECK,DEFAULT,BEGIN TRANSACTION,COMMIT,ROLLBACK,SAVEPOINT,AND,OR,NOT,EXISTS,ANY,ALL,UNION,UNION ALL,INTERSECT,EXCEPT,INT,VARCHAR,CHAR,TEXT,DATE,TIME,DATETIME,BOOLEAN,FLOAT,BIGINT,NUMERIC,DECIMAL,BINARY,VARBINARY,JSON,UUID,TEXT,ENUM,SET,ARRAY,ROW,CASE,WHEN,THEN,ELSE,END,COALESCE,NULLIF,EXPLAIN,LIMIT,OFFSET,LOCK,GRANT,REVOKE,WITH,RECURSIVE,TEMPORARY,TRIGGER,EVENT,FUNCTION,PROCEDURE,VIEW,SEQUENCE,DATABASES,DESCRIBE,SHOW,USE,CONVERT,CAST,COLLATE,PERCENT,RANK,ROW_NUMBER,CROSS JOIN,NATURAL JOIN,INNER JOIN,OUTER JOIN,RIGHT OUTER JOIN,LEFT OUTER JOIN,EXCEPT,INTERSECT";
        String[] keywordArray = keywords.split(",");
        for (String keyword : keywordArray) {
            sqlQueries.add(keyword.trim().toUpperCase());
        }
    }

    public boolean isQuery(String field){
        String[] words = field.toUpperCase().split("\\s+");
        for (String word : words) {
            if (sqlQueries.contains(word)) {
                return true;
            }
        }
        return false;
    }
}
