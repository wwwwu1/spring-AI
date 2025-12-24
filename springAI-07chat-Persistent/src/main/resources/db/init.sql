-- 创建租户表
DROP TABLE IF EXISTS chat_message;

CREATE TABLE chat_message
(
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `conversation_id` VARCHAR(255) NOT NULL,
    `role` VARCHAR(50) NOT NULL,
    `context` TEXT NOT NULL,
    `created_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE=INNODB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci


#SELECT * FROM chat_message;

