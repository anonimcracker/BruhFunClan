
CREATE TABLE if not exists `clans` (
  `clan_id` varchar(45) NOT NULL,
  `name` text NOT NULL,
  `balance` bigint(19) NOT NULL DEFAULT '0',
  `exp` int(11) NOT NULL DEFAULT '0',
  `ally_damage` tinyint(4) NOT NULL DEFAULT '0',
  `glow` tinyint(4) NOT NULL DEFAULT '1',
  `color` varchar(12) DEFAULT NULL,
  PRIMARY KEY (`clan_id`));

CREATE TABLE if not exists `clan_members` (
  `member_id` varchar(45) NOT NULL,
  `clan_id` varchar(45) DEFAULT NULL,
  `check_balance` tinyint(4) NOT NULL DEFAULT '1',
  `withdraw_money` tinyint(4) NOT NULL DEFAULT '0',
  `deposit_money` tinyint(4) NOT NULL DEFAULT '1',
  `invite_members` tinyint(4) NOT NULL DEFAULT '0',
  `kick_members` tinyint(4) NOT NULL DEFAULT '0',
  `toggle_pvp_mode` tinyint(4) NOT NULL DEFAULT '0',
  `change_clan_name` tinyint(4) NOT NULL DEFAULT '0',
  `add_home_point` tinyint(4) NOT NULL DEFAULT '0',
  `remove_home_point` tinyint(4) NOT NULL DEFAULT '0',
  `use_inventory` tinyint(4) NOT NULL DEFAULT '0',
  `toggle_member_permission` tinyint(4) NOT NULL DEFAULT '0',
  `change_prefix` tinyint(4) NOT NULL DEFAULT '0',
  `clan_chat_message` tinyint(4) NOT NULL DEFAULT '1',
  `clan_chat_view` tinyint(4) NOT NULL DEFAULT '1',
  `available_homes` text,
  `prefix` text DEFAULT NULL,
  `color` varchar(12) DEFAULT NULL,
  `glow` tinyint(4) NOT NULL DEFAULT '1',
  PRIMARY KEY (`member_id`));

CREATE TABLE if not exists `clan_inventory` (
  `clan_id` varchar(45) NOT NULL,
  `slot` int(11) NOT NULL,
  `item` text,
  PRIMARY KEY (`clan_id`,`slot`));

CREATE TABLE if not exists `clan_homes` (
  `clan_id` varchar(45) NOT NULL,
  `home_name` varchar(45) NOT NULL,
  `home_location` varchar(255) NOT NULL,
  PRIMARY KEY (`clan_id`,`home_name`));

