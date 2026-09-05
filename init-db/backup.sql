-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: db_ecomerce
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `db_ecomerce`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `db_ecomerce` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `db_ecomerce`;

--
-- Table structure for table `administrador`
--

DROP TABLE IF EXISTS `administrador`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `administrador` (
  `id_administrador` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  PRIMARY KEY (`id_administrador`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `administrador_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `administrador`
--

LOCK TABLES `administrador` WRITE;
/*!40000 ALTER TABLE `administrador` DISABLE KEYS */;
INSERT INTO `administrador` VALUES (1,2),(2,9);
/*!40000 ALTER TABLE `administrador` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `boleta`
--

DROP TABLE IF EXISTS `boleta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `boleta` (
  `id_boleta` int NOT NULL AUTO_INCREMENT,
  `id_pedido` int NOT NULL,
  `tipo` varchar(255) DEFAULT NULL,
  `id_vendedor` int DEFAULT NULL,
  `serie_correlativo` varchar(255) DEFAULT NULL,
  `nombre_destinatario` varchar(255) DEFAULT NULL,
  `correo_destinatario` varchar(255) DEFAULT NULL,
  `total` decimal(38,2) DEFAULT NULL,
  `fecha_emision` datetime DEFAULT CURRENT_TIMESTAMP,
  `archivo_pdf` longblob NOT NULL,
  PRIMARY KEY (`id_boleta`),
  KEY `idx_boleta_pedido` (`id_pedido`),
  KEY `idx_boleta_vendedor` (`id_vendedor`),
  CONSTRAINT `boleta_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedido` (`id_pedido`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `boleta`
--

LOCK TABLES `boleta` WRITE;
/*!40000 ALTER TABLE `boleta` DISABLE KEYS */;
INSERT INTO `boleta` VALUES (1,34,'COMPRADOR',NULL,'B001-00000034','Albertito Perez Chavez','sotido5607@divahd.com',767.00,'2026-06-27 21:18:38',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1653>>stream\nxœ­X\Ín\ÛF¾\ë)\æR@’\õ\îr—KúTYaRµ¶¤JL€¾0\í°E…”m \è[\æ	ú\09y\ÎPK‰´%Yj¦\Æ\â~\ó\íü\í\Ì~\î\\†\ó·„†\ğ¶\ãx`<Ã”€pŞ‘\æ\Î4<\â_®¹\ïg\Ò\Ñ\ÒÇ§2\\û0yw\ğ«ü®Ó½\îM~\Â\ñU¯@\ğzú\ËhS\Öc}vş\Ù	\Â\Î\ïÏ•~¿R\ïúL\ZR€p\ãIÀ½¿FIœ\Ã8\æ\Å:!W0–0(’y½‚«$¨ÒŠ\ï%Uıx¹Î£\Å\Üt¹¸9­\õkT¤\0şxÀ/£\â\ç¸ø”­\Ø,K\Ù*~®O\ÈR¡o˜Th^Á<§f^…\æ\íN\Ø{´\nHN\È\Ú5¿FŒ\â’yd&\Îü\ZŠãº®ùqG]®‚°oø\Ã)\ï\ÂA\nBaP¥˜’ÿ…\à*è‡“¯\ÃA¿wÈ„JĞ¦,-\ğÄ‚—œ‹×¼üqT\r\àQ†¶£|\æh\ğ¸i%\î2n`Ñ™†¡µ‡c1¬\Ğ\ÃQsB\ÓbB\ñ+¡%)\ö¤…°BÑŒH\\\ÏG\ó¡)\ŞF++!H‘¯|.\é\érS¦ƒ\ã¢&m\\æº ¥Á\ó%\äqç¶¡€—ş¢—]W0^x‡~\Èe\Óø\ß,¿\é\Æ\Å\Í\ÙÅ¾`+1|—\áVw \İ\Ş\âcœ¯“u\ã8¿@ÿS\ô9´|CC•«}\Ş‡Uc%rEmq\÷\õq-\Ò0€=Z\ŞÆ³O\ÌcÒ¤H¾/«¤¤\ÚAu¥9\ç\î¹\ä\Ò).„wœ&7û(\\g\ËxV\ìyL\Ë\Úú\î+\Âk\Ş8ŞœUª}‡qï¾³<-\÷=\î²#›–‚9¢†\Ó\r{“_ƒ°\×I\ã)|‰3;>…¤‡I\àlŠJû.¥Š\ëI\ÂH­H*\ÜZ½\0B©kj(VnS&–ye“\Ğ\nmÖ“J<…7\ë­p(‰\ñ¦ü=Y|°\ØZ\ëHLcd\'™©	\âi\Z—\'¥v˜/\ã\Z·^u\É\ÃH©ş”\Ê\ã²7\Ùi,|¯Ş°˜\á\È\é\ïs2‘7Á´?Œûƒ¯\ÃS‚ÿ¬\èøØ…x\ÇØ \ã˜rNf3f\ğ~88\Õ2Š<\ê\ÌEa\ö*\÷d.ƒ\ë\ñh\í²«$£(¢‰N%\Ò\è;³ƒ S+\İ\Z\ÄA³øzCf2NkZ&L™bMŒ­±\Ê\óN\á–}—EbœR\÷\Ì\r¬lŸ]E\ïi¬¢bS½E\Í\È[\ÌÒ€S¢%°\ÂE\Ô\ÔQ{\÷\óo·\Ù2+`°Œÿ¤\ód†\Â0KŠú\Ñr/\É\ònŸnky«¼\âW®„dº±§\é9¸š¿\â|¾u\É\éøZ”ı\ğø\'–›0Uù\'ªE\İn¤ÔŠmA\Ze$µb[fH+¹-Lu~U0Vn¿¥r‰U\ö[©]\öo!j1\Ø\Äfÿ¦jm`l\öoa(ûŸ`4{‘)@QÏ«\÷u9£ƒwy\ôaµ7%¨*\à\ö]Clr\r0ş\ób¾QHA§C>\ôK\Û)?PAÿ¡Œ!Z†\\)(Ò­Œ4•ib[˜Jn	CÚ•)a\ä\Î+¥\Ğ\ZU›jş±\Â\ÏJ†s¼Ò’¦™=°w\ì\Ã&Xx?\áŒrÌ¹\Ê!‡\î\\\ÔÙ¸d9\î]!\Ìzwã†w‘\'v­½[ÁTrK˜šgd\İ3R¶\Ç@Õ¦:µ­\ğÔ»b\Ó{\ÌÃ¼\ÅQ\Ê3{®)ª6\ÂQØ»º8±1CºO ¯\n¤¢ºü\Ì\×%\Í\r\Ó\ê0ƒ=­úÚ¸\Ï|}d\ZgC­Æiœ³‡,º\íj8\Î|Ö§•´Ø˜•“o)L\í‡\Ú\÷/b\×\á*p*i,ºe\\WÕ¤p¢\nšnømU\ìl\òL]ƒ\ÊiFj*©\ÖL³\Ão\Ò\Ø\ÛKIzƒ‡F8\Ó\Ñ\ğ¦A\ôÁ0M\ñ\ó”n\ã\à˜\ğ\ß\Ğ\r\ósÁ9”\ãù\ó\Ú+ûE£i(\ï²\ä\æzSs\í\Ø\Ó\'E\Ü$^\åqA×˜³\äû’”\Ärh_D\ğ\äZjwt\ì\Ğ¡¥\àSr;Á\Ê\ö…~¶,\î\ëŠ{˜g³û\Ùd/!^À*\Ë\×Ñ‚\èL\ß{\á<>>²\â~­\Ù]\ö\Ñ^·¦³+v\õ\ÎN~‰\Æe/\ã\Öy´,n\ã<™cK$\Ğ½4ú’-¿E°Š\òŠ8‡QNk¯¤I‘FØ‚C´Z$³\è¸y¤(¯³\á\Ğa\ğ/\ì-fIT)\ÈB³]‘Z{£~\å\Å\ë\Õ\"šÅ»\ñ\ò?<\ZŒ\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260627211837-05\'00\')/ModDate(D:20260627211837-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002032 00000 n \n0000002165 00000 n \n0000001869 00000 n \n0000001736 00000 n \n0000000015 00000 n \n0000002077 00000 n \ntrailer\n<</ID [<a4a8faaed9961432ae81b83bb5e348110dbe722819b93682588218aed8d8dc7c6a374f0e13f7a1caa430cdbaf3ac1278e8a1cdb3f8ed568c361431a8010a0c76><a4a8faaed9961432ae81b83bb5e348110dbe722819b93682588218aed8d8dc7c6a374f0e13f7a1caa430cdbaf3ac1278e8a1cdb3f8ed568c361431a8010a0c76>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2216\n%%EOF\n'),(2,34,'VENDEDOR',2,'BV002-00000034','TecnologÃ­a gdani4l','dani.guerrero@tienda.com',767.00,'2026-06-27 21:18:41',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1690>>stream\nxœ­X\Ín\ÛF¾\ë)\æR@’\õ\îr\É%}ª¬0©Z[R%&@_‰vØŠ¤C\Ê6\ô-\ó}€Š¼@gV¤DZ”,Hcs¿\ï\Ûù\ã\ì~\î]½\ó·„\rÁm\ÏrA»š)Á²\'!\È{œ\Ù\ğ„ÿs›{.p&-[zø©4·=˜½;ø§ü®×¿\Ì~\óƒ\é\Õ`\èƒÿzş\Ëd\ns6`Cvü\Ù\óƒ\Ş\ï½\Ï¿W\Ñ;“š\è°n|\ğ\à‘Á¯\ác\å0\Í\Ãe~±@H\ë\Ì\ÃFE¼Ì³Wp\'\á*[1\í¾D5Œ\Òu®.\à¦\Ï\Å\ÍØ¶ı\Z‰À\ß\0øÇ°ø9*>e\÷l‘%\ì>\Ú\ç\ÒzšI…\îÌµj\îU\è\ŞşŒ½G¯€\ä„l;\Ú\õZ`Á(.™Kn\âÌ«¡X\ã\è\Ô\å\ä\Ê\ğÆ‡ş8yJ\n“B+Å”üÿ$øWş0˜}†ƒC.T\ÜÁMki<\ğÌƒ—8—¯¹ùg©\Z\Â9\Âä¶¥<f\Ù\àr’\Ê\Ğ\È\Ä5¬z\ó\Ó0l\ÛÅ”)1J£+†¥\\\æ „M‹	Å«ŒD\ì\Ê¢4*ˆfJ:\à¸ú}\Ù7\æ–‚ˆ<\åqIŸ×¦,™˜9.\ØR\"’`€<\ê\İ6¸	=\ì8‚\ñz\Æ[\ôb6ş\Í\ò›~TÜœ]´e›Á\ğ†[İ\ô«Q¾\×L£<úrhİ†“”«6\î7\ã\ÑaN\ìA¨-\î¿>\Î\"5\ÃÈ·°¼ŸBXF\à\'qOS\nKR9\í úRŸs\ç\\r\é€\Â=.ApJ¶	\×Y\Z-\Ã\ÃÄ®\ËlY[ßŸc/˜c·›úã›³£¤¶g1\îµ\î;\Ë³\ïix—\Ù4&%j8ı`0û\Õ\Ú:@V;L´±q”İª\Ä<\Ş-\ï\Ñ\"\ÍV\Ùİ·\î–a\Z«U£´«Pg.·<ª«\ÎÚ´1SlÕ¦ƒ ¨=)Mª,œ]Å¾\0B½B\×PJ»+Œ©d|±¨²\êK£\Ëz¢TV¹¾4u\r[If‹–¶q°½—\Ş\á\ÓXX’i6S\Ş^\ß0\ïf\Ûb>,°\nÙ…BQşP\Ã3_\Ìz0\Øi*<\×\0oTHl)¨\éˆ\Ï}²7ş|8M‡£¯\ãS‚¿¬\äx8\÷¸\Ç\Ô`\à(&§ª™2x?\êEwOÖ¢°k(\çd-£\ë\édøİªËˆQ\ôB%9•urJc\ì\ô‚\\­\ì\Î ºÅ³w0\ä&mu†¡e\Ò\ÚÁ˜kble^°ŠZ•¦B‘˜§47î…™\İQ\Ô\Ò6PaF¢¾¨9y‹iXbJ\ôv˜£¨‚\æ:\ê\àaù\í6K³Fi¸ú\'ù˜\Ç4\ÆY\\D0\ÓE´Z\Å\é]w\éù’¢\â\'W›KcO\ósplşŠ\ó6ü2$§\ã\Û\ÂL\à/\àŸ\ØşË‚©\Ú?©PºS’z5\Ù¤\ÑF’\Ò\ì\n\Òl\0Iew…©\Ş_Liwß’Y¢eUı¥Õ­ú·µ\ìRVÿ¦–j]`\Ê\ê\ß\ÂP\õ?\Ãh9œ3<i\Ñ2§uªœ\Ü3x—‡!;­%A]·o\ã\Ü\î\æ9ªÁC“·\ß\Ì7„T\äq\ny\Û`Å~h?\æu\ô*Ò…›VZQ2$[uâ‹¦kma*»#±\ãz‚‘Û°lŒ\ÎH­«Ù«4„V2K²l:?µ„v\ÄŞ±§o\áş„§¢cÑ•ºCh‘PµÁ\ÚC+„şÁ\Ğnb°­¤·Y\ç\ÈV(•\İ\r¥YŠ\ì0WÈ¬«\Óxi<¬\Ø\Å.s±f\ñ\å¶\İ\ËT#“`puq\âP†\"\\&\r\Â=Å„©¨-\ïÛˆ°¹f¶:,¢e2\Ã`kg/\ØGNÿ`9\æ\Ö\ÌÆ&u\ã5{È©\ÕPcy‚š›°nÍ•\ñ-\r·œb\Ø}¯?\ö\"Iv\Ë\â\Ø4Ë–,\í\Ï(Ÿ\É9•gœ”*+š‡\ö(rNtY“¤’\ØtÒ£)¥u¸’\ô„6“}-AD™¥\ó\Éø\æ~\àGş8˜\Ì\ñûœ.\á˜\ğ\×0œŒ\ósÁ9˜{‚ı£¶kHm\Zœe™vgnXm.pR}şI98‹\îó¨ ›\ÔEü=…8!\Ó\Ü¬Bxv3	µkBvèš²”\àQ+·$§½$³´xX­#(`™-T“A”B´‚û,_‡+’3?\ğ\ô\ôÄŠ‡4\\³»\ìcy\ã{Xf•‹»Ô‡_qGiTÀ:\Ó\â6\Ê\ã%\Î\Ø(\İ0H\Â/Yú-„û0¡ˆrX\ä¤\öHIx39„\÷«xw\æBMz³\ôKºp\ØX\ÄaA® -2QH´\å¥şu˜ÿ­\ïW\á\"Ú7ÿ918‡\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260627211841-05\'00\')/ModDate(D:20260627211841-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002069 00000 n \n0000002202 00000 n \n0000001906 00000 n \n0000001773 00000 n \n0000000015 00000 n \n0000002114 00000 n \ntrailer\n<</ID [<34902a70b93752182bffe6b8a133970d2b83f3b40b9358d64b56296077c9ccde1b94c3acb731f9eb65ee19c0d6d9db7806dfbc30ae59dac5d533bba5314cb0f5><34902a70b93752182bffe6b8a133970d2b83f3b40b9358d64b56296077c9ccde1b94c3acb731f9eb65ee19c0d6d9db7806dfbc30ae59dac5d533bba5314cb0f5>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2253\n%%EOF\n'),(3,35,'COMPRADOR',NULL,'B001-00000035','Makanaki Makanaki Makanaki','Makanaki@gmail.com',295.00,'2026-06-28 14:51:42',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1636>>stream\nxœ­X\Ín\ÛF¾\ë)\æR@’\õ\îr—KúTYVRµ¶¤ZL€\0¾°2“¨E•”m \è[\æ	ú\0=yÎ¬–iQ²TLE~\ó\íü\í\ÌşÑ¹Œ:\ço\r\ÑÇ€	S¢û„(\ïp¦\á	ÿr\Í\Ã\08“–!^•\á:„Û·\Ê?uº7½\Û_\Ñ\äº\×À\à\õ\ô§\ñ¦¬\Çú\ì,ú½3ˆ:¿vş(\õ‡¥z?dÒz,kW\î=2ø9~œ\'9L\òø>ƒA±N@H\ïL\ã%‹ù}½‚\ëy\ZQ¥3ÁKªú\ÉrÇ‹¸\ërqwZ\ë×¨Hü\ğˆ?\ÆÅI\ñ9[±Y–²U²¯OH«04L*4¯`W1¯B\óvo\Ù;´\nHN\È\Ú7A\Ø\0#Fq\É2ga\Å\ó}\ß|¿£.\Ç×ƒ¨Wx?E=RŞ…ƒ„Â 0J1%ÿ?\nƒ\ëA?ºı:\Z\ö{‡L¨-\ÚHkg¼\ä\\¼\æ\ö\ã\é\nÀ6Â†¶§B\æi¸i)\î3n`Ñ™†¡u€\ã0œ\Ğ\ÃS\óB\ÓË„–BKRH\á„¢‘>øAˆ\æCSÖ¼VVB¢P…\\\Ò\Õ\çÆ¦ƒ\ç£&m|\æû ¥Á%\äI\çcM·ş¢‡}_0^\rx>\ä²i\òo–\ßu“\â\î\ì¢)\Ø,F\è3\\\ê¤{‰—\ñ—9\ì\İ‚\Ø\ĞÀpåª‰\Æ\ÕhxX=V#_T^\î¾>®E\Z†AĞ \åM2û\Ã}ƒt^Ì¿-«¤\Ä\ÚAuep\ÎısÉ¥B]hqœ&	7Mn²erVL\Ë\Êû\İ)V…)Ö½\É`twvT©=\Æ\Ã\Æugyj\×=‰?eG-\óD§û¡7\Ôb\Ò\nŸ\à,\à^H1`x›ªbƒß§\\\ñI\0©)R…_É @(wM\Å\ÉmalfaW.\Ğ\æ}R‰\Û\ğ\æ}\'\Êb|„©°!V[g‰yŒ\ì$3 5A<\Ïc»Uj…ø0¾\ãW\Ë.¹I\à—\n½±ûeo±\ÓX„Ş°˜\â\È\é\Ïs2‘«Á´;œ\ô‡_G§\ZÿY\Ò	±\r	±A\Ç1\å\Ìf\Â\à\İhxªey48™‹\Â\ÔUş\É\\†7“\ñm\Ô2»,EMtJ\é\äFß™™Z\é\Ö š%\Ô;2“\ñZ\Ã\Ğk\Ò\ÛÁ\Ø«cle7<…K}J‰qJmÜ˜\íŸ}E\Ïi,¡bSº«µz‹i\r\è0%Z+\ÌQTA}@5Jf\êzo’\Ù\ß\Ëù,Ã¥]\Â\ôi¾}†\Ë\ÅCÒ¤Ô™Ü©%wÇµ*!™®-fzA\È_qŞ„\ï|q:¾¶~ÿÄº\ï2¥¬û\ÄBµ(ØµJ”:±-H­~¤NlR\Ïü´”\ÛÂ”W	\ã\ä\öK²¯Q¦½“Ú¥ı¢ƒm@\\\Úoa*¡\ÖÆ¥ı†\ÒşF½³\á™u»º©·¯¼\Í\ã\Ç»ªÆ” r€\Ë\÷\r]°µA68¼„ûU|£2‚,N»}ƒ>\ô¥\å\Øª\äß•1DË+\ÅBº•‘¦2­ClS\Ê-aH»2F\î¼b…\Ö¨Ú”“xV2œ\à•–4\Ç4xv\ÈŞ²\÷[_ü€\Ó\É1\ç*zŠs}š”Hg\íx\å¸w•şN\çn¼°s.\Ò\Äî¡µsK˜Rn	SqŒ¬:F\Ê\ö¨Ú”»µ;Wl\Z\â€˜¶8?¦\á|¢l \ZG½\ë‹2$`j\ntµbBTT–\÷\\mhn˜V‡4´d”\Èá¯Œ\á\à\áLa¨¥Â°3µm\öE·\İ\ÇA\Ïù´”³r\ò-• wSùıE\ì*\\	\î\á %CwŒ«ª\êNT\á@\Ó\r¿­ŠM\ö\ÔÕ¨œf¤º’’a\Å4;ü:\ÆVJ\Ò40\Ô\ÂA¸€œGp5\ö‡ƒQ4\ÂhlO\á\à\ô‡£şú\ãp~.8;’\ïÑm¦\ößa\ÉÍ±¦\æ›±\çW\n¸\Ûd•\'_\Î\æß–0OI´ƒú\"†gÇP9›c‡\Î…r\Û\óÖµ—(\ô³e\ñ°X\'P<À}6{H‘M\É’¬²|/ˆ\Î\ôİ¨]À\Ó\Ó+–\ñš}\Ê~sÇ¬‡i\àÈŠÍ¼‡#“§_¢q9O–I\ë<^“|~ŸD\Í\ĞK\ã?³\å?1¬\â<†\"\ÉaF”\Ó\Ê#\é¼H\ãe¯\óY|\Ü<R\Øc,Ox´Ï¿À;‹\Ù<.\Èd¡Y†.ŠI­;I¿‰\ó/\Ézµˆg\ÉnªüASS\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628145141-05\'00\')/ModDate(D:20260628145141-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002015 00000 n \n0000002148 00000 n \n0000001852 00000 n \n0000001719 00000 n \n0000000015 00000 n \n0000002060 00000 n \ntrailer\n<</ID [<ea76ceed79691b1fed15006d51c637d879b2a80e5334c48f6fd32e99a12efc544acddbbd2a7f2fb9ec34df4a9b8448bab40d99008da7530aa35b3546a7564678><ea76ceed79691b1fed15006d51c637d879b2a80e5334c48f6fd32e99a12efc544acddbbd2a7f2fb9ec34df4a9b8448bab40d99008da7530aa35b3546a7564678>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2199\n%%EOF\n'),(4,35,'VENDEDOR',2,'BV002-00000035','TecnologÃ­a gdani4l','dani.guerrero@tienda.com',295.00,'2026-06-28 14:51:56',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1679>>stream\nxœ­X\İn\Û6¾\÷Sœ›\Ğ2$EŠR®\æ8n\ç-±½X-P 7š­¦Z-Ë•œ\ö–}‚=@/†¾ÀÎ¡%[Še\Ç*–\0µO#~\ß\Ç\ó§C~\é\\\ó7„†\àc\Ç\ñÀx†)Á¼#!\È:œix\Â¹\æ¾œIGK?•\áÚ‡Û·ÿ”\İwº7½\Û\ßÁ\äº\×À\à\õ\ô—\ñ¦¬\Çú\ì,ø³3:¿w¾”ü~I\ïúL\Z¢GÀ¸\öIÀ½G¿†q”Á$\ç)\òuB:¯`\Z.a˜\Ç\ó,}\×q¡ÒŠ\ï%ª~´\\g\á\â\îº\\Ü\Öú5)€¿\ñaşs”JWl–&l\í\ó	i	}Ã¤B\÷\n\æ9\÷*to\÷–½C¯€ä„¬]\ãù\r0‚`—\Ì#7q\æWP\×uÍ\êr|=zp5€\÷ƒQ\Ğ#\ò.” &…QŠ)ùÿI\\úÁ\í\×Ñ°\ß;\äB\Å]Ü´‘\Ö\Ï<xùsùš\ÛGW\È6·\å3Gƒ\Ç]HJ\Ã 7°\èLO\Ã\Ğ\ÚÃ”)0\n£-†£<\æ\"„¦Å„\â—FK\"\ödQ%D=%]p=ı‡¾¬…sK	AD¾\ò¹¤O—[‹L\Ì\\´”ˆ$˜/ ‹:k\ÜŒv]Áx5\ãú¡˜M£\Ó\ì®\åwgM\Ùf1|—\áVw İ›\ğs¸?\ÇP~9´rÃi\ÊUû\Õhx˜»+*‹»¯³H\Ã0\ö\r,o¢Ù§\æ’8¿/S\nGRA\í º\Ò;\ç\î¹\ä\Ò¡.´8.ApJ·	7\é2š‡‡‰=iYYßb7˜b¿›FwgGIµ\ï0\î7\î;\Í»\ïIxŸ\Ù4¦#*8\İ½\É\à8§q™h¢\âhytŸ\Óx·¼D³eºHï¿…p?—±Z\ÔJÀx\n•q\æqÇ§\ğ°\èœM³µ\æRiºŠÂ“Â¤\ÂÀº\Ù\ì \Ô*L¥°\Û\Â\ØB\Æ\÷Š*Š¾0Ú¬\'J\å\ë\ãP\Ó\ĞJ2-\Zº\ÆÁ\î^x‡û\Ì`UIf@j¦ü½¶a_\Í\Úa>>,°k©…BQşR¿³_\ìû¹7\n\Øi*|\ÏoTH\ì(¨\éˆ\Ïs²«Á´;œ\ô‡_G§:ÿ³”\ã\ã\Ø\ãSƒ£˜œªf\Â\à\İhxªg\Ü;Y‹Â–¡Ü“µo&\ã\Û`Ğ®º¬E\ïS’SZ\'§4\Æ\Î\ì \È\ÕJ·q\Ğ-¾\ŞÁ›Œ\Ó\Z†–IgcK¬±u–}¿*jU†\nEb\ÒØ¸f\çuWQKS\Ø=…ˆº\Õw\Ä\Ó:°À”\è	\ì0GQUT\ì”š²o¢\Ù?\Ëx–\â\Ö.aú¯gŸ\àr\ñ5‘./h)\ŞqV%°«\Ô63=\Ç$\ä¯8o\Â/bq:¾v\ò~ÿÄ¾_TJ\Ù\÷I…2­²Ó¯€lÌ¶ µş‘f[z\å\'¥\İ¦|q•0…\İ~Kv‰‘e\ÙV»²\ßBTr°\rHQ\ö[˜Jªµ)\Ê~Ceÿ£>\İp\Î\ğ„E\Ë\Ü\ÆYr¼b\ğ6Cœr\ZK‚\Ún_\ã¼\î\æ9ªÁÃ’¿\ß\Å7„T\äq\ny\ÓDÅ~i?\öµ\ò*Ò…›VFQ2$[u\â¦mmaJ»%±\ãz‚‘Û°lŒ\ÖHmÊ¡«0„V2Gr4›\ZB;do\Ù{†3·\ğ~\Â\ÓĞ±\èJsRh\ñ¨,-¡j:{5‡V\éŒ\ì&»\ÈJz‹µl‰R\Ú\íP*1‘Õ˜\Èƒp‰Ì¦<„\Æ\ó¸Š\Í0\ì1K\ÏN^\ÓuL9ú@0z\×\'c(\ÂÃ²ÄœÁ³·¯˜P u\å½X[š¦\Õa\r•±¿\ì#‡~p\\{Y¦±¡IS{\Ërj9\Ì8¾ \ó\å&¬[sa}KC-\'ƒvß«½HRƒİ²¸šfØ‚e£ı\å39§\òl€“BeI³\ó\ĞeMÎ‰.«“”\ëN\ÚqÔ¥4\ÎV’0v¢¯$ˆ(²t:]À\Õx\ÚFÁx\n£±½„\Ğúc\èGÀù¹\à\ì\İÀş	Û³s£±\í\Íql³³\÷ªšPŸR\n\ŞF«,\Ê\éşt_Bœio!<»„\Ê\å ;t9YH\ğ©‘;’\Ó5\Şú\é2X¬#\È`\ÎT“B´„h«4[‡’3}7\ê\ğ\ô\ô\Ä\ò‡e¸f\÷\é\Å=\ïax†U\n\î\Ñ\ö—q´ŒrXg\á2ÿe\ñ<\ÍIº¡—„¥\Ëo!¬\Â,„<\Ê`F’“\Ê#Iœ\'\áŒRW‹xw\ö\ZMú.s\ÌKºpÔ˜\ÅaN® \ÍRQH´\ÅUşM˜}Ö«E8‹v\Ç\Ìÿ\0\Æo3’\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628145155-05\'00\')/ModDate(D:20260628145155-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002058 00000 n \n0000002191 00000 n \n0000001895 00000 n \n0000001762 00000 n \n0000000015 00000 n \n0000002103 00000 n \ntrailer\n<</ID [<f61f23d23faaaef16cbe96a943e968de67ff4163e2808fa55eeb9f373d258fc7253a58340eeda97e682fe3873bb81b52b2a24a25598a5bd86ac68affc78f3088><f61f23d23faaaef16cbe96a943e968de67ff4163e2808fa55eeb9f373d258fc7253a58340eeda97e682fe3873bb81b52b2a24a25598a5bd86ac68affc78f3088>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2242\n%%EOF\n'),(5,36,'COMPRADOR',NULL,'B001-00000036','gaea gaea gaea','xojeg27645@disiok.com',1532.82,'2026-06-28 22:16:27',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1688>>stream\nxœ­X\İr\âF½\ç)ú&Ul\Õ\îxş¤™\ñU0V6$6v@N*U¾Q°\ì\åû\"^§Ry\Ë<G.Ryt	$XÚŠ©\ÚH\çœ\é¿iÍ¯½‹°w\ö\0\áAø\ØSŒ5LzÂ¬Ç™/ø\Î=\î,p&•\'~j\Ã=“GÊzı\ëÁ\äû ¼½\Z>L¿½¹…)°!{ş¯„½z¿Vü®¢\÷“†\è°n|\ğ\à3ƒ\ï¢\Ï\ó8ƒ\Û,zH!\È\×1©\Ş\Ã4Z\Â(Ÿ?d\é{¸š\'\Ñ	*O3cß¢\Z\Æ\Ëu-\Î\á¾\Ï\Åı;\ğ<\ïi€?\0>\ãQşuœJWl–&l¿\æ² t†I\îÌªš{5º·?aw\èœ=\ßXw\0FŒ\æ’Yrg®†¢|\ß7_¨‹›« Àe\0?\ãp@\ä}8*AhL\n£5\Ó\ò¿“\\\Ãp\ò\çx4s¡´h#\ìy\ğ‚s\ñÊ¯œP#Š\ÔV\Ú1\å\å>$•a¸Ï¸Eo\Ú\Ã\ó,fL‰Q\Z]1”¶\ÌGn&W!ˆ\Ø\Ê¢4*ˆfFú\à[‡\îCW6¢^\ÖB‘ÓKú\ô¹)\ÊAù\È\äŸù>xR‚\àš9	Y\Ü{l\ğ\"^t±\ï\Æ\ë	¯\èB6ÿN³û~œß¿;?”l†\ó.u\ÒŠ\â¶o\Çn\ÛPcŠr}ˆúr<:N‰\Èµ›ûN³H\Ã0\ğX¾‰gŸ\"xˆ!H\æùüŸ\åqJ¡$\Óª/\í\÷\Ï$—>Hy.ü\Ó°0¸9$\á:]\Æ\Ñqbk™\'k\÷\÷§\Ø	¦\Ø\ënƒ\ñı»“¤SŒ»ƒ\ëN³¤X\÷m\ô”X´L‰\ZN?L¾\ÂA#\Õxg–+G©h1ùÕ¦™9\ïS‰øVFRš” Â¯\Î T²¦†R\Ú]aŠ‚\Â\ö®\Ë\â+.\÷%î¾›ûK\ãX\ñ\â%L»\Õ{´É–Ş‘X¾¨N2\Ò#ˆı\ò-vHO1‡\ã=~½\ÛR„Q¾¨\ï_Šmr0Y;\ÎÀ+5\Ğ!\ğzaZ¹¦\Ã\É\èv8ús\Ü\Ö)ø\ÏJ\Ã\éÃRƒcZµVs\Ë\àn<j\ëMµ­µh¬^\í·\Ö2º¾½™„A·\ê*\Äh\Êh’SY­S\Zcgv\äj\íuQ\è\ç\í`\ÈMFu†¡Û¤\ÚÁ%\Ö\Ä\Ø:«\Ø\ç´\õ˜¡®Œ\×¦\×a`\Å\Ø\ì\ã&ˆ\Â.*6\İ[Ôœ¼\Å,XbJ\ôv˜“¨‚¶ÿ:\ê(Yeqf\\?\ÂE–®?\áü{ı8[;\Å^\à§ù\ã\î\ò_\à\òyµˆƒaºH³c£\\ƒC;¹\Í\ö:Ÿ²\ôú2v¥~Š«=-_\ãhà«ºş\é`±;\÷\óCeX\Û3x[”x›¡\å&R–]µ‰);¥º«lÌ® f””fWfI*»+LµV0¥\İ}I\Å-\ÆdW\Út\ì![ˆZv){\È¦–l]`\Ê²…¡²‡Ñœ”8\æ¦\0=¤\ñP½•nV>f\Ñ\ç§´ƒEA½—»±Ñ€£ªÁ \÷zK\ØRM\à\ÈN„\â\ĞPÊ^´\â\í_X4¤\ëTC\élmT*;t\å*«*˜\Ê\îC\ì#“\Ûfct\Æ@j\í*Œq$¸’)\rZY\Z	w\Ä>²N\Ó\Â~…9§\â+­ºE|\Í~Á)l\ëøJ¥\Ş[ù%\Ñİ„a]\Ô\Ùx$m\İ\n¦²;\Âl#Sx¦ŠLatÆ´{”\Å\÷ıØŠ\Í|m™\Å\ÂŠùúÀ)G5MAx®\Î[\Îw(Áb\ğpg4œfBƒ\ÔÔ›_{sÒ‚­O™\ã\"yE1{J\î‡û\Ä=(\ßP\Úy\Ø\ØdqHµUsÌ©Õ„¤p\rÒ”qİš‹Â¹d2ˆa\÷½~Ù›$\r\Ø-††«Še£}rON[\rpRª¬hvzEÙ\Ó\ÒeM’Jb\ÓI;¦”ƒs–¤+Œ¥À\ÕRD”y:½Ÿ\Ã\õ\è\n~¸GÁ8¼™B8	F\ãp\0?\Ã%ZÃ›1Xy&8‡\â\éÿ\õ°h‹Q\Ñx\ô˜¡”W>®cYqs\ïş\'¥\á$¦Q•NGg\ó–0/&\×\âL`Á\Şi#ÔşØ±yµ”\àh“PR1\ñ–‚aºÌŸ\ë\ògxHg\Ï	ŠI!^B¼€Uš­£©™Ş\á9¼¼¼°üy­\ÙSúKyˆ{\\m	\Zvbñ¦Œ‹y¼ŒsXg\Ñ2Œ³ùCš“\ô\Â ‰~O—E°Šp¢\Ïq”Ÿ‘\ä¤vI2Ï“\è\Æ)D«\Å|\ö\Å!\î\äLÈ·t\á\Ì1›G9¹‚<4K1BÑ–\ç\ô\×Q\öÿx½ZD³x\÷\ğú/ju*¬\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628221626-05\'00\')/ModDate(D:20260628221626-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002067 00000 n \n0000002200 00000 n \n0000001904 00000 n \n0000001771 00000 n \n0000000015 00000 n \n0000002112 00000 n \ntrailer\n<</ID [<26f94bbee6295da2fecff4ce79685d665230449d625d96e80a31b6315b02ad97624f12f0a6e77cfcd7c4263edf09be21845d32c7c6ddf6415ef9e7b28496b2ac><26f94bbee6295da2fecff4ce79685d665230449d625d96e80a31b6315b02ad97624f12f0a6e77cfcd7c4263edf09be21845d32c7c6ddf6415ef9e7b28496b2ac>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2251\n%%EOF\n'),(6,36,'VENDEDOR',8,'BV008-00000036','Tienda de Adam','Solovyov981@gmail.com',1532.82,'2026-06-28 22:16:40',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1710>>stream\nxœ­Y\İn\âF¾\ç)\ÎM%\"%“ù³=\ÎU	\ñni’g«J¹ñ‚“¥Å˜µIRU}\Ë}^Tû=g°ÁNÁ«	8‰ı}Ÿ\Ïßœ™|éœ‡\Ów„\á}G\ğŒÇ´€pÚ‘f\Îx\Æw\îp\ß\0gR9\Ò\ÇO\íqÇ‡\Ñû\Ê:İ«\Ş\è— ¼¹\ì\õN\Æ?]\ßÀ˜\õXŸ…¿w‚°\ó¡\ó¥\ä\÷Kz\×g\Ò#z,kŸ\Ü{b\ğs\ô4‹3¸É¢i\nA¾ŠAHu\ãhƒ|6\Í\Òc¸œ%\Ñ*G3Ï¼EÕ«,šŸÁ]—‹»#p\ç‰4À\ß\0Oø\Ç(ÿ1\Î?§K6I¶Œ_\ó	i	}I\îÌ¨Š{5º·;b·\èœ\×3~Œ \Í%3\ä&\Îü\nŠr]\×ûş@__a.ø\Ã‘wa§¡1)<­™–ÿŸ„\à2è‡£¯\ÃA¿·Ë…š»øĞ´x\áÁóœ›n_Ê­ \ì‘#ln+\í3\å€\á.$¥\á!\÷`\Ş†\á8S¦À(Œ¶J\æ\"„C7Š_\Z-!ˆ\Ø\È¢0JˆzJº\à\Zı‡¾¬…sKAD¾\ö¹¤O—{¶”‹L\Ì\\”ˆ$˜/ ‹;\÷5nF»®`¼š\ñŠ^³qüoš\İu\ãü\î\è¬)\Û,†\ï2|\Ô-H\÷!Š# ·]w¬Y1=¹nb½v³a\÷qE\å\æ\î\É~\é1ŒyË»x\ò9‚iA2\Ëg\ß»)…’TH[¨®4§\Ü=•\\º \å™p\÷KœÒ¬A\ÂUºˆ§\Ñnbc˜#+\÷w\Ç\Ø\Æ\Ø\çn‚\á\İ\Ñ^R\ÇWŒûÏf‰}\î›\è!\İ\óĞ˜6JTpºao\ôs6\Õ~…\Ös™hb\rg\ñb\ï£J\Ì\à\í\í\Å\õ$³7’Z\æ{F£0\ÎW>e¾ÁZS\ë\æeKÌ¥Štu\'…I\õ€å²­\Ó7@¨Cx”\Ânc\ë—]\Ôza´¹Ÿ(µ*\î/Œ]½\ÂÑ’9¢¡Y\ìl\ê…w¸\Ï<,*\É<\Óş«naWdG1/Xµ\ÌB¡(¨\Í\Ù/vY\î\rCv˜\n\ßX\àµ\n‰5\í\Ñ!\ğz\á,\ä\"\÷Gƒ›ş\à\ë\ğP§\à/K9>N;fŸ\Z\Å\äP57n‡ƒC=£)\à\æ`-\Z;†v\Ö2¸º¹…A»\ê²b4-£$§´NiŒ·… Wk§5ˆB·ø\Î†\Ü\ä©\Ö0t›T[[buŒ³ì²ª]T¯©P$h\n\Ó\ë00;¦»šÚ™\Æ\æ)\ì \Ô\'o0­L‰À³UĞ´QE$\Ë,\Î\Ó,‚«{8\Ï\Ò\Õgœ·¯\î\'+_\ñ\é3ü:»ŸÁmş	.—\óøO\è§\ó4\Û5:\Ö9<,\É\õú:Œ²´I}»B?\Å\Õì—¯¹f®ª\êŸ»\ïs\Ş\ÄP„\õp‡+šu\Şd8p)Ê®\\DH‡lÑ½km-)Ì¶ µf”f[zIJ»-L¹\n–0…\İş‘\ì-\Ú/{Haµ\ë!ˆJ¶)z\È¦’lm`Š²¡\ò£>&q\Îp—¦µC«FÃ¤t½d\ğ>‹\"—\Z‹‚z>>\æ$ú3\Õ\à†\Ë½$¬	©&p‡@„\Â4r zû…Ö…\ï,\ZR\æQ49¥C²±\×\Õ\Ó6\Ë60¥\İ†Ø±SP|üM`\ÖFk\Ûüû}Gh%S\Z4NÎºqc3`\ï\ÙG†\ó»0?\àj_t\Îb\Ş!\Ñ8¦»–S4û\ÍÑ•Jù=±]a[\Ô)½\ö±-aJ»%\Ì6.Û¨´¿Ir^/\ã*Ö“µaF€Â®\ë4œ§”s„\×a\ï\ò\ìÀ\ÉE”\ñhU\ó58h\êÊ¯½>\ÓÁ¦§¼\İ\"\Z\Æ;[Æ’/C½\ç\è\0”ƒ>\Â-M\Úã°š]n-g#\åy4®cº1\çÖ»dxd\Ã\ö{\õ²7Ij°G ‹K–µ\ö”/\äÊ³N\n•%\Í\ÖC¯(krtY¤”XwÒ–£.¥qÂ’t\ÅzUIQ\ä\éøzxWƒKøp;‚ax=†p†a~ƒ´ú\×C0\òTp\ö¬\á\õ˜h\ì\è9t¼¤„Yo\×Q 8\ğ¾ü¤,\Å4£\Ò1\ìd\öm3;²Úı<‚ÇšP9cd»\ÕB.»wi5}CB?]\ä\óUù#L\Ó\Éc‚jRˆ\Ïa™f«hNrÆ·\Ã^x\Ï\Ï\Ï,\\D+\ö~*‹w\ËÀ=1\özI\õ«Ş’q>‹q«,Z\ä\÷q6›¦9‰@7\ô’\è¯t\ñO\Ëgù‡ø	IN*—$³<‰\Î`˜B´œ\Ï&\Ñ~\÷HaOã¤‘\ÔW\ŞĞ…\Ó\Æd\å\ä\n\ò\Ğ$\ÅED[üG\à*\ÊşˆW\Ëy4‰·\Û\Öÿ\08\İC\"\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628221639-05\'00\')/ModDate(D:20260628221639-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002089 00000 n \n0000002222 00000 n \n0000001926 00000 n \n0000001793 00000 n \n0000000015 00000 n \n0000002134 00000 n \ntrailer\n<</ID [<52483a6174958f340fac2091e6dd4c256323da3c488e4a8e3f6fc9f7458e0cfea3190423e1f53c84733c4e82138327fc0d0aaabcd1c87932cbd540bcf5a10306><52483a6174958f340fac2091e6dd4c256323da3c488e4a8e3f6fc9f7458e0cfea3190423e1f53c84733c4e82138327fc0d0aaabcd1c87932cbd540bcf5a10306>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2273\n%%EOF\n'),(7,37,'COMPRADOR',NULL,'B001-00000037','zzzzzzz zzzzzzz zzzzzzz','doyexam742@disiok.com',1532.82,'2026-06-28 22:29:25',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1689>>stream\nxœ­X\Ûn\ã\È}\×W\ÔK\0\r0\Ó\î\Ù\İ~Š,k\'JlYk\Ñ,\à®L\Ï(E-)ƒEşr¿#Áş@ªZ¤DÊ’L\"¦\Ê&\Ï9]·.\ö¯½«¨w\ñƒ\0@\ô\ÜSŒ5Lˆz¢¼\ÇY\0¯ø›\ÜY\àLª@:¼j\Ã\÷ŸOş+ÿ\Ò\ë\ß\îÿ6Š¦7ƒ\áFŸf¹›ÂŒ\rØ}ˆş\ÑE½{¿Vü®¢“†\è°n\\	x\ğÁ_\ão‹$‡i?e0*6	©>\Â,^Á¸X<\å\ÙG¸Y¤\ñª@3cß£\Z&«M//\á±\Ï\Å\ã‚\ài€|\Ã\ÆÅŸ“\âk¶f\ó,e\ë\ä-Ÿ\Ğ&5ºW0«j\î\Õ\è\Şş={@¯€\ä„„Æº#0‚`4—Ì’›8s5†¡ùş@]\İİŒ¢\\\à§\Ñ$\ZyNJ\Z“\ÂhÍ´üÿIİŒ†\Ñı\ï“\ñppÊ…ZĞ¢\ô8\ğ\à\ç\â\÷ej\0g\ÔŸ\ÚJ;¦°<„´27°\ì\Í\ÚaÅŒ)1J£+†Ò–…\ĞÃ„\â*£#[YB”F\Ñ\Ì\ÈB\ë\Ğ}\è\ÊF´\Ñ\ËZ\"r\ÚqI×_*D¦À„,!\×\ÌIÈ“\Şsƒ€ûx\Ñ\Ía(¯\'¼¢…l–ü7\ËûI\ñø\á\òX²y2\\\ê¤ÿ\Û\ö\×S\Ïo5`®r}L\Ã\õd|š[Q(j\÷?g‘†aaù!™\á)Qº(¬NS\n%©ª\öP}i/xx!¹A\ÊKy¬1\Ô$`…psL\Âm¶J\â\Ó\ÄÖ²@Ö\ïÏ°%Ì°\éMG“\ÇgI§wG×\å©_\÷4ş’Y´L‰\ZNÿ\çÁt\ÔHHc5\ŞÁ™\å\ÊQBZ,µm)>\óC*”\ĞJHK“\ÒT„µ\òy„\n\×\ÔPJ»+Œ/+l\òº,Á\Ò\è\ò<Q\â¼}¾4N•0\ŞÂ´;R\Ã\'[m\é‰EŒ\ê$3 ‚8,b¿OŠ9¼Ÿ	\ë=—Â‹\"\ğ‡ºÿ\â7\ËÁ$b\íT8ë·*$\Ö7j:£C\àıÂ´r=š\r\ï\Ç\Ó\áø\÷I[§\à+9g{N\ri\ÕZÍ”Á\Ãd\Ü\Ö3š\"j[k\ÑXº:l­e|;½»:V—£)£INeµNiŒ\ÙC«u\ĞD¡[\\°‡!7\Õ†“j\ãK¬‰±s–\ß\í´\r˜¡–Œ\×¦·a`~xq+DOa\Û\Ö-jN\Şaz–˜=\æ,ª ! :N\×yRdy·\Ïp•g›¯8\ß>\Ï7N\ñ§Wøû\ây\Å/pı²^&ÿ‚a¶\Ì\òS]ƒC»€¹\í&;I¾\ä\Ù1\õe\ìJıW{^¾\Æ!Tuı³Àbw\î#\ç\ÇÊ°¶g8¶(\ñ>C\ËM¤,»j!RvJuWÙš]A\Z\Í(-Í® \Í6’VvW˜j¬`J»û’ü#\Æt_\Út\ì!;ˆZv){\È¦–l]`\Ê²ƒ¡r€\Ñ“8\æ¦\0=¤\ñj½”\î\Ö>\ç\ñ·G´£EA½—»±Ñ€sªÁ\× \÷vK\ØRM\à\àN„\â\ØDÊ~h=ş\í\ßY4¤\ëTC\é\îlT*;t\å*«*˜\Ê\îC\ì#“\Ûfkt\Æ@j\í*Œ­q\"¸’)\rZY\Z	w\Ì>³Ÿ\Ò\Âş	_u\Î\ÅW:Zu‹ø\nœ˜C\Ï)l\ëøJ¥>Zù=\Ñİ†a]\Ô\Ùx1m\İ\n¦²;\Â\ì\"\ã=SE\Æ1$\í%„ÿ~[±¯-³X¸B±P9ë¨¦)ˆ\î¢Á\Íe\Ëù%X\îŒÆ€\ÓLhšz\ó›`o\Ï[°\õ)sZÄ‘!\Ïs \äa¸Ï¼×ƒ\n\r¥]€Mú£ªšSN­&$…k¦Œ\ë\Î\\z\ç’a\È †ı\÷úm\ï’4`w,\Z®*–­\ö\Ê9my¶Ài©²¢\Ù{\è\reCNK—5I*‰M\'\í9šR\ÎY’\î0–WKQ\æ\é\ìnr	·\ãø\ña<&\Ñ\İ¢û\Ñx\r\àg¸Fkx7+/\ç\à_ı\ß‹ÖŠ& \×¥‚\ò]ËŠœ{¯”†\÷	ªtF:_ü±‚…Ÿ\\ıÀ2†ƒ3G¨\0²S\ój)Á\Ñ&¡¤b\â=\ÃlU¼,7	/\ğ”\Í_R“A²‚d	\ë,\ß\ÄKR3{˜¢Kx}}e\Å\Ë*Ş°/\Ù/\åQ\îi´%hPØ‰Å»2®\É*)`“Ç«\â9\ÉOYA\"\Ğƒ4ş-[ı\'†uŒ}£üœ$§µ[\ÒE‘Æ—0\É ^/\óø¼w¤\ğGe¸“3!\ßÓ…3\Ç|\ä\n\ò\Ğ<\Ã\ÅD[\Ö\ß\Æù?“\ÍzÏ“ı\Ë\ëÿ\0”¼/-\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628222924-05\'00\')/ModDate(D:20260628222924-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002068 00000 n \n0000002201 00000 n \n0000001905 00000 n \n0000001772 00000 n \n0000000015 00000 n \n0000002113 00000 n \ntrailer\n<</ID [<1c3f01d03a701d003ab792187500d1696f9e461e09cef972fc411cc3c7989c1aeaa3dc0f535caa03a330ec12c84719fcaa6f54b06682347313acbd99cd326894><1c3f01d03a701d003ab792187500d1696f9e461e09cef972fc411cc3c7989c1aeaa3dc0f535caa03a330ec12c84719fcaa6f54b06682347313acbd99cd326894>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2252\n%%EOF\n'),(8,37,'VENDEDOR',8,'BV008-00000037','Tienda de Adam','Solovyov981@gmail.com',1532.82,'2026-06-28 22:29:38',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1708>>stream\nxœ­Y\İn\âF¾\ç)\ÎM%VÚÌŸ=\ã\\•wK›\Zœ­*\å\Æg—cj“MU\õ-û½¨ú=g°ÁNÁ«i\Í\Ù\Ø\ß\÷ùüÍ™\Éo½‹¨w\ö\0\áA\ô\ĞSŒ5Lˆ\æ=	Q\Ş\ãÌƒ\'ü—{<°À™T\ğª\r\÷¸}\ğWù\Ç^ÿzpû}M®\Ã\Âw\Óoo&0e6do¢_za\Ôû¡\÷[\ÅT\ô~À¤!z¬€W|f\ğ]üy‘\ä0\É\ãya±I@H\õ¦\ñ\nF\Åbgo\áj‘\ÆG¨<ÍŒ}j˜¬6y¼<‡û>\÷oÀ\ó¼wH¤şøŒ¿Œ‹¯“\âS¶f³,e\ë\ä%Ÿ00Ljt¯`V\ÕÜ«Ñ½ı[v‡^\É	\Ù\ó\rZ`Áh.™%7q\ÔP”\ïû\æ\ËuqsF¸\áC8DŞ‡ƒ„Æ¤0Z3-ÿ?	\áU8Œnÿ\Z†ƒC.\Ô\ÜÇ—6\Òy\à™/>pn\ßq\÷Q¦†pDp¹­tÀ”–ûV†A&n`Ù›†\áyS¦\Ä(®J[\æ#„GJP!ˆ\Ø\Ê¢4*ˆfJú\à\Û\0ı‡¾l„sKAD¸¤«Ï«\å#3ß‚\'%\"	È“\ŞCƒ€»€\ÑÍ¾/¯g¼¢\Ålšü“\å\÷ı¤¸sŞ–m#\ğ¾\ê¤ÿ\Ç\ö\å\õ\Ğs[nLR®Û¸/Ç£ÃœØƒ|Q{¸ÿ\î8‹4#\ß\Â\òM2û\Ã<0]‹W‡)…’TN{¨¾´g\Ü?“\\ú \å¹l\ë5	‚S²µH¸\ÎV\É<>Ll-\ód\íùş{Á»\İ$ß¿9J\êŠ\ñ \õ½³<u\ï=‰?fG^\Z“G‰\ZNÿ§Á$<\Îi|&\Ú(£E²:ú“xÿxy?i\Ìã´‘ü\ÆjTÅ™\å* \ä·XnjÛ¿\\•ùT”>¢\è´4©$°b\ö¥ú\n5	SC)\í®0®„qE\Ñe¹—F—\ç‰R«\òù\Ò8\Ô.<-™\'Zú\ÅÁ¾^z‡\Ì`EIf@zL/\Z†[”=\Å¼Y`ù5\Ò\n…¢ü¡Nç¾¸•y0\Øi*ë€·*$\ö\ÔtD‡Àû…9Y\Èe8Ş&\Ã\Ñ_\ãS‚ÿY\É	p\à±\Ç\Ô`\à(&§ª™0¸N\õŒ¦€Û“µhl\Ú?Y\Ë\èzrs…İªË‰Ñ´’’œ\Ê:9¥1vfA®\Ö^g…n	¼=¹É¨\Î0\ô˜T{WbMŒ³\ÜÊª}T¯©P$h\n\Ó\Ë007©ûšÚ™\Æ\Î)\Ü,\Ô5\'\ï0KL‰ÀsU\ĞÀQG¥\ë<)²<†\ë¸È³\Í\'¹¯f›@\ñùü¸xXÀ]\ñ3\\>®—\É\ï0Ì–Y~hzlr,\É\í\â:N>\æY›ú2v¥~Š«=._s\Í|U\×?=,\ö x\ËyC\Ö\Ó<®h\Üy•\á\ÄE¤,»j!²C\÷n´µ´4»‚4šQZš]Ašm$­\ì®0\Õ*XÁ”v\÷Wr\è \ê!¥Õ­‡\ì jy\Ø¤\ì!;˜Z²u){\È†z\È3Œ\æ˜\Ä9Ãš\Ö­\Z-“\ÒÍšÁû<ş\ã¸\ÔZ\Ô[\ğ\õ1\'\Ñ\÷˜\é¨\÷\\Á\Ë%aKH5›\"¶…ı\Ğû¸/´.|aÑ2C\Ñ\ä”\é\Î\ŞVO\×,\ÛÁTvGb\ÇNA\ñ	v\Ù\Z1\\\ó/!\Ü\÷¡•Li\Ğ86\ë\Ö]Íˆ½g\ï\Â~…›ªc\Ñ8‹™S¢+pF\÷§h›\õÛ£+•zk\å—\Äv„}lQ§4\İc[ÁTvG˜}\\\öQ\éş4’z\ÕF¼4\ÇUl\'kË¬\0…{]\ßk9R©\æ(ˆn¢Á\Õù‰“Š°>(khU48h\ê\Ê/½=\ÖÁ¦§\Ìa-\ã+cO\É\ç¡>rz\0\ÊCa‹Ç–&İ‰\ØN\Í!·V³‘2†¦\ÓmLw\æ\Òy—C1\ì¿\×o{•¤»c\ñº¸b\ÙjFùLÎ©<[\à´TY\Ñ\ì=\ô‚²!\çD—5I*‰M\'\í9šRZ\',Iwl7PµeNo\Æ\çp=º‚\îF\ãQ8n¦İ†£q4€Ÿ\à­\á\Í¬<œƒ;hx9&Z7$\ZN˜”°\Û\í:\n\ä\Ş\çW\Ê\ÂÛ„fT:‰-ş]ÁÂ¬ng¿Œ\á\Ù\É&ÔÙ¡AµT€Ë®\Å}ZM_‘0\ÌV\Å\ãr“@\ñ\ól\ö˜¢š’$KXgù&^’œ\é\İx\Ã\Ó\Ó+W\ñ†}\Ì~.OŒ\ËÀ=1\özI\õ«^“q±HVI›<^I¾˜g‰@7\Òøl\õw\ëgù‡øINk·¤‹\"\ÏaœA¼^.f\ñq\÷H\áä¤•\ÔW^Ñ…\Ó\Æl\ä\n\ò\Ğ,\Ã\ÅD[şQ\à:\ÎM6\ëe<K\ö\Û\Öÿ\0\Ã\òE\Û\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628222937-05\'00\')/ModDate(D:20260628222937-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002087 00000 n \n0000002220 00000 n \n0000001924 00000 n \n0000001791 00000 n \n0000000015 00000 n \n0000002132 00000 n \ntrailer\n<</ID [<cd6e3041d4280c42c3c3e16e785e1ceaf749284e2bc48eb4bcabf10e5919117b2033da6108cb1a106758fe1aaa1840d1f75c9de008c67177b05bd52dc784cc8e><cd6e3041d4280c42c3c3e16e785e1ceaf749284e2bc48eb4bcabf10e5919117b2033da6108cb1a106758fe1aaa1840d1f75c9de008c67177b05bd52dc784cc8e>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2271\n%%EOF\n'),(9,29,'COMPRADOR',NULL,'B001-00000029','Daniel Daniel Daniel','Daniel',5310.00,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1643>>stream\nxœ­X\Ín\ÛF¾\ë)\æR@’\õ\îr¹KúTYf\\µ¶¤JL…/¬\Ì$jEQ!e(ú–yŠ¼@g¨¥DÚ”LµSc‘\ß\÷qşvv¿\ô.\Ã\Şù;Â…\ğc\Ï\ñÀx†)\á}OB˜\õ8s\á	ÿr—ûp&WúxU†»>Ì®~•}\ê\õo³_‚pz3¼ÿ4™Âœ\rØ…\ô‚°\÷k\ïK\É\ï—\ô\Úg\Ò=–Àµ+ü=.\ã¦YtŸBoc\Òy\óh\r£|yŸ¥o\àf™D\'¨\\ÅŒ\÷\Z\Õ0^o³huw}.\î\ÎÀuİ·H¤\0şx\Ä/£ü\Ç8ÿœn\Ø\"M\Ø&~\É\'dA\è&ºW0Ï©¸W¡{û3\ö½’²«\ç7À‚Q\\2\ÜÄ™_Aq´\Ö\æûu9¹	\Â\\\ğ!‡\"\ï\ÃQ	BaR¥˜’ÿŸ„\à&†³¯\ã\ÑppÌ…J\ĞKYx\à™/9oy\ñ#«\Î;¡F©\í(Ÿ9.x\\CR\Z†k\Æ\r¬z\óv®\ëa\ÆXkt\Åp”\Ç4B¸\ô0¡ø¥\Ñ‚ˆ=i!¬QB\Ô3Rƒ\ö|tº²m\ô²‚ˆ|\åsIW\ÍMQF&\×h¦5¸R‚\àŠù²¸\÷±FÀ‹x\Ñ\ÍZÆ«	\ï\Ğ…lÿ›fwı8¿;»hJ¶\Ã\×_\õ\0Ò¿Š\Ö\ËxµË±‡w0Q¹jp5\'\Æ>¤E\å\áş\Û\Ó,\Ò0Ë»x\ñ9‚û‚d™/¿­S\nGRI úRs}.¹\Ô ü\Ş\Ô*°<¸i’p›®\ãû\è8±\ç1WV\ïÏ±Ì±\ãMƒ\ñ\İ\ÙIR\×w\÷\ß;Í’â½§Ñ§\ô\ÄKKÁQÁé‡ƒ\Ù\ÏA8¨%¤\ñ\ŞÄ™\ÇŸ\Ò\Ãpv-¥\È|M…¢=I‰5)M…®”\Ï+ T¸¦‚b\í®0EYa“W¶­\Ñ\åy¢\Ä5x\÷¼5•0\ŞÂ”\ßP\ÃG[­\õ\Ä\"Fu’.A</\âbt\æ\ã\ÍøŒ®\ö\\Š0ŠÀ_\ê>Å‡b±ŒC\ÖN…\ïÀ;\ë5\Ğ!\ğ~aZ¹\n\æ\Ã\Ùh:}·u\nş³”\ã\ã\âRƒc\Êi­f\Ê\àıx\Ô\Ö3Š\"\êµÖ¢°z•n­et;\ÌÂ [ube4\É)­\Ö)±3rµr;ƒ8\è\ß=À›Œ\Ó†“\Î¦(±:\Æ\ŞY\Åj§\ğ•}M…\"1Oi†{V\ÏZ\Ñ}.vQ±\ëŞ¢\â\ä=f\á@‹)\Ñ\ØaN¢\n\Zª¨7\Ñf›n\à:Jpú­·¸\n.\r}}	³Ám¥u¸%¥`x§9®\êÚ©’\Î\Ï‡>\Î\ßp\Ş\Ä`cÑÁ\å\ØW\Ä\ë-;¿­•²\ó“Õ¡e\×zQbÍ® µ’X³+H½\ö“\Ò\î\nS.]%Œµ»¿R\ñˆe\á[«[\á\ï!*y\Ø\Äş¦’l]`l\á\ïa¨\ğŸa\Ô\Ç¹)@Ñ°\ë6\r8“\rƒ\ë,zŒp´j,\njøú\Ú\Ğ\çTƒ{ÿe\ßRM\à´M„M\ã*ú¥\×)>P/ÿÎš!a†‚)(’½B•\éœd{˜\Ò\îC\ì\Ê0\ò—\ÂèŒÔ¦\ÜúX\ãHl%\Ã-¼r%md\Zb;b\×\ì\Ã	Xx?\à\ö\äTx•C!m^ƒ®.8k\ç+§\ã\ë‰\ï\î.‡\è¢N!:G·„)\í0•\È\Èjd¤ìÔ¦\\²­\ñ<ºb7{\Ì\Ã\Ê\Å}”g\ZN(\Ê\ÂI8¸¹h9•¡\Ã\'0ÖŠ	RQg~\ë\İ	6>\ÇW\Ğ0—a¬]\Ü½ˆ\ö‰­88¸µ04Ya\æ™\Új{Ì§û¡†\ã–\ÏFµ´V;\ÇrŠ.%ªıPùşU\ì*\\	\î\à~J\Z‹nW©\êZRX\Ğd§oOq\ğ\Éºš”vNª“”\n+®9\à\×e4\ÎT’\î }C-!„M\Éùd|\Ã\Ñx8¸\İ@8\Ã\Ì(‡“9\\‚\ß`8\ç\ç‚s(v\ç/\÷\Ó^1.\Z—¶\ÅA–Ümº\\\àP\öüJ97‹7Yœ\Ó\æbùm\rË„\ÌbÏ¾Š\àÙ™ T\èØ±B+Á§\òvƒ½\í5	\Ãt?¬¶1\äpŸ.T“B¼k7i¶V$gş~</\à\é\é‰\å\ëh\Ë>¥¿Û³\Ö\ã2p\ëŠC½ƒ[\'\Ç}M\Æ\å2^\Ç9l³hŒ³\å}š“t\Ã ‰şJ\×ÿD°‰²rœ¹$9©Ü’,\ó$º€q\n\Ñfµ\\D§\İ#Eq–\å‡–ƒWt\á|±XF9¹‚<´H1D\Ñ\Ú\ã\ô\Û(û3\ŞnV\Ñ\">\ì.ÿTA3\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002022 00000 n \n0000002155 00000 n \n0000001859 00000 n \n0000001726 00000 n \n0000000015 00000 n \n0000002067 00000 n \ntrailer\n<</ID [<edd8820f5e5917f570011c226148ce713a43d8aa36f62780b5ec23dad8f7895e94a97f6f9561576f521bc542705ef201607a971a99726550fbb810d7012a8f73><edd8820f5e5917f570011c226148ce713a43d8aa36f62780b5ec23dad8f7895e94a97f6f9561576f521bc542705ef201607a971a99726550fbb810d7012a8f73>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2206\n%%EOF\n'),(10,29,'VENDEDOR',2,'BV002-00000029','TecnologÃ­a gdani4l','dani.guerrero@tienda.com',5310.00,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1685>>stream\nxœ­X\İr\ÚF¾\ç)\ÎMg\ğL²\Ş]­´Z_c\Å%µ‚’‹oTPZ„ˆ„\í™N\ß2Ï‘‹N^ \ç,H¶À(S{&pb\í\÷}:{v¿t.\Ã\Îù;Â…\ğS\Ç\ñAûš)\á¼#!\Ì:œ¹\ğ„ÿr—8“+\r~*\Í]“\ëƒ\Ê\î;\İ\Û\Ş\ä\× \ß\ôúo§¿Œ\Æ0e=\ÖggáŸ \ìü\ÖùR\ò›’\Ş3Lj¢GÀ¸\öIÀ½G\ï£\ÇEœÁ8‹\æ)ù&!70V0\È\ó,}7‹$:B\å*¦ı×¨ú\ñj“E\Ë¸\ërqw®\ë¾E\"\ğÀ#ş1\Ê\ó\Ï\éš\ÍÒ„­\ã—|BZB£™T\è^Á|§\â^…\î\íN\Ø\ô\nHNÈ®§}\Ó\0#Fq\É|rg¦‚\âx§<P—£› \ìÁU\0ƒa\Ø#\ò.” &…VŠ)ùÿIn‚~8ù:\ô{‡\\¨¸‡/­¥\õÀ3^~\ä\\¾\å\öGV½wD°¹\í(\Ã|\îAR\Z\Z™¸†egz\Z†\ëú˜2Fa´\Åp”\Ï<„pi1¡˜\Òh	AÄ¾, \n£„¨§¤o\Ğ\è\ËZ¸1·”Dd”\á’>=®m=82!0\ó|p¥D$ÁŒ€,\î|ªp0z\Ø\ó\ãÕŒw\è‡b6ÿM³»nœß]4e›\Å0\ÃWİƒt¯¢\Õ\"^\Â\ö\ãĞª-3¦(WM\ÌW\ÃÁaF\ì@¨,\î¾=\Î\"5Ã¸7°¼‹gŸ#˜\Ç$‹|\ñ}u˜R8’ŠiÕ•\êœ{\ç’K„¹\àMı \"ApJµ	·\é*G‡‰}Ÿ¹²²¾;\ÅN0\Å^7†wgGI]\ã0n\Z\ß;\Íû\Ş\ã\è>=\òÒ˜:¨\àt\Ã\Ş\ä}6\Õ…V{L4±†‹xu\ôU%f\ñ~y7Œg«t™\Ş‹\à~É¤–µ\nĞ¾Bqœù\Ü1T>Öœ³mb¶\Ô<ªLAQ{R˜TX6ûz}„:…® v[[Ç¸­¨¢\æ£\Íz¢TN±¾0\õWIæŠ†¦q°¹\Ş\á†i,,\É4H—)\ó¢kØ\Ùu˜Á‡Va-»P(ŠÀ_jw\ö‹İ{Ã¦\Âøx«BbCAMGt|^è“…\\\Óşd0\î¾Ou\nşg)\Ç\à\Ô\ãSƒ£˜œªf\Ì\à\Ãppªg\Ü?Y‹Â®¡¼“µnÇ£I´«.+F\ÑvJrJ\ë\ä”\Æ\Ø\é=¹Z¹­At‹q\÷0\ä&\í´†¡e\Ò\Ù\Ã\Ø«c\ìœe·WE­JS¡H\ÌSš\Z_„\Ùq\İS\Ô\Ò6Pa¢®¨8y‡iX`J\ôv˜£¨‚¦*\êM´Ş¤k¸œ·«\r\î¾\rÂ»¾„Iï¶‰²pxAJÁ\ğs*®˜\çTI§\ç€c&\ço8ob(bq:ƒ\Ë\ZT^e8±\óµRv~Ò¡t«ü4­\Ù¤\ÖA’\ÂlR¯ı¤´\ÛÂ”[W	S\Ø\í_\É.Ñ²,ü\ÂjWø;ˆJ¶)\nSI¶60E\á\ï`¨\ğŸa\Ô\ç\Î±h™\×8P\Ö®³\è1\Â9§±(¨!\à\ë»8°ÀLG5xZ2/ûø–j\Ç{ò¦™Šı\Òû\Ø/\Ô\Ì°hH¾¶ÒŠ\Ò!\ÙÙ¨w™¶Y¶ƒ)\í–0Ä\ë	F\î³5Zc µ.¯\Â8\\\É\Êq\é\è\Ô\Ü»f\Ş\Âÿ	D\Ç\â+\õ)Á8^{–P5¿šƒ\ë‹\r\í6û\ĞJ\Ú\ÊZG¶D)\ív(• \ÈjPd‹i¸\Ä@f]\Ä\ãy`\Åv\"\ö™U‹g(¿\éJ¦œ …½›‹\'2\ác\ğ0i°@bBTÔ˜_{{\'ƒ}\ÏÑ‡E4Œel\Ï_/\Â}\ä\èg¯\Ì\\\ìjR\×6\ÛCn-g\Z\Ç:in»3—Ö»4\Ûr2ˆaÿ½úØ«$5\Ø‹\ç\Ò([°lµ?£|&\çT-pR¨,i\özAY“s¢\Ë\ê$¥Äº“\öu)C–¤\'´\ì+)\"Š<†\Ğû#€\ÛÁ\r„<\Ò‚a8š\Â\Õ øú£!p~.8{M\ğ\ò¤\í\ÛùQ\Û\ç8¶\á\Ù\ëU—TŸRN\âu\çt:[|_Á\"!\Ó^,#xv-	•;Bvè²`¨™;’\Óm\Ş+ú\é*Xnb\È`\ÎT“B¼œs\×i¶‰–$gúa\Ø/\à\é\é‰\å«h\Ã\î\Ó?Š\ë\Ş\Ã2\ğ,«8Ü§NüŠŒ\ËE¼Šs\Ød\Ñ*ÿg‹yš“tC/‰şNW\ß\"XGY9\á3’œTIy]À0…h½\\Ì¢\ã\î‘\ÂŞ¦I\ãQ\ÓxE³E”“+\ÈC³Cmq£eÅ›\õ2š\Åû\ã\æÔ°2B\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002064 00000 n \n0000002197 00000 n \n0000001901 00000 n \n0000001768 00000 n \n0000000015 00000 n \n0000002109 00000 n \ntrailer\n<</ID [<3c1d74418b94f70d965e3ab96292865511299d001af5f19375ba23317715ca9034abe264abc89c2ae253673a47a4a7b797cba85d58a861ad8e0165f5f756a0ae><3c1d74418b94f70d965e3ab96292865511299d001af5f19375ba23317715ca9034abe264abc89c2ae253673a47a4a7b797cba85d58a861ad8e0165f5f756a0ae>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2248\n%%EOF\n'),(11,30,'COMPRADOR',NULL,'B001-00000030','Daniel Daniel Daniel','Daniel',2242.00,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1640>>stream\nxœ­X\İn\âF¾\ç)\ÎM%\"\íN\æ\×c\çª\Ø-mœ•VÊK¼»´§v~¤ªo¹\ÏÑ‹j_ \ç˜1\Ø\Ä¼j\"Åœ`\ß7\ç\Ïg\æ\Ï\Îe\Ø9\'@?u”Ö·L\ï:Â¬Ã™gü\Ë\r|\àL*#¼j\ËM\0³\÷¿\Ê>wº×½\Ù/\Ãpz\Õ\ëaøvş\Ód\ns\Öc}vş\Ş†_;–üAI\ïLZ¢GÀ¸v%\à\ŞƒŸ£§eœÁ4‹\îR\æ1©\ŞÀ<Z\Ã(_\Şe\é¸Z&\Ñ*£™\õ_£\ê\Ç\ë‡,Z]Àm—‹\Û30Æ¼E\"\r\ğ7À~\å?\Æù—\ô-Ò„\İ\Ç/ù„,Ë¤F\÷\næ«Š{5º·;c7\èœgı FŒ\æ’ù\ä&Î‚\nŠ\ò<\Ï~ .\'WÃ°ƒ!|\Ã‘w\á ¡1)¬\ÖL\ËÿO\Â\ğj\Øg_Ç£~\ïµ E[Yx`Ïƒ—œ‹·¼øQ¼pD(R[\é€)>\÷ )\r\Ë=\Æ-¬:\ó\Ó0Œ\ñ1c†3\Úb(\í3!=L(Ai´„ b_:g”\õŒ\ôÀ\ótº²m\ô²‚ˆpIWÛ¢”‡L\Æz\Ì\óÀH	‚kH\È\âÎ§\Z/\âE7{`¼š\ğŠ~(d\óø\ß4»\í\Æù\í\ÙES²\Çp©;\î Z/\ã\Ô.‡\ŞÀD\åºIÀ`<:LŒ}\È•‡»o³H\Ë0ü\r,\ï\âÅ—\îb&\Ë|ùm}˜R(I%µƒ\êJsÎ½sÉ¥\"¸\æ¸,n›$\\§\ëø.:L\ìû\Ì\È\Ê\ó\İ9\öƒ9v¼\ép|{v”\ÔŠ\ñ q\İi–\ëFŸ\Ó#‹–‚)QÁ\é~\ìM‡µl´¾\Æ;8\ó¹\n(}\Ìµ\é\'E\Ú{T%/	 q&\å¨\ğ*µ\ó\nU­­ 8»-LQS\Øáµ«?g´y(\ñ¼y\Ş‡\êoa:h(\àƒ}\ÖyGb£:\É,HCû\\¼$bŞŒ\ÏxÕ†K\áEøK­§øP¼){ã¦\"\ğ\à\n‰Åš\èx¿°\'\çı\Ùh\Ú}Ÿ\êüg)\'À\Ä?¦Ç´:YÍ”Á\Íxtªg4E\Ô?Y‹\Æ\Ò\Õ\Ş\ÉZF\×\Ó\É,lY]…MMrJ\ë\ä”\Æ\Ø\Ù¹Z›\Ö \n\İ˜¹Éª\Ö0\ô˜T;˜¢\Ä\ê[g¯:K<*‰yJÜ‹0°br\ö4\İg°…ŠM\ë®\ö\ê-f\á@‡)\Ñ\Øa¢\nš\0ª¨ƒe¾Ha\ğ˜¥0ÿ¶Z\â\ä;Ÿ`ü\á\Z§\ß\ğ²‰\Ò9Ü‘R0ü\ãœZHfjK™Ÿƒ\òùÎ›\ğ]$N\Ç7»Š\Ø\Ã,\à{\'\ö}W)e\ß\'ºEÃ®u¢Ä™mAjı#qf[z\å\'¥\İ¦|q•0\În¿¤\â+Ê²wV»²\ßBT²°\rˆ+û-L%\Ù\ÚÀ¸²\ß\ÂP\Ù\ïa\Ô\'¹)@Óœkšf›\É=ƒ\÷Y\ô\áT\ÕX\Ôpù¥6¨·-Á\Ë.¾!¤šÀA››&U\ôK\Ë)>P\'ÿÎš!a–‚)(’­Bµmd[˜\Òn	C\ì\Ú0r—\ÂhÔ¶\Ü\õ8\ã@l%\Ãİ»6’\ö0\r±±\÷\ì\Ã\áWø?\à\Î\äXxµ¢^3®WpÖV\ÇWiù\Ñİ„a]Ô‰D\ë\è–0¥\İ¦YŒ”\í1Ú–/lg\ìGWlfbŸùX¹¸…\òm\Ã\áD9A8	{W\'\Îd(\Â\Ç\ğ	ŒµfBƒ\ÔÔ™_\Äzs:‚O\Ù\Ã\n\Z¦2Œ5\Î/£}d/dÁ,\ÍU˜y¶\ö¶=\ä\Ó\íH\Ãq·\ç¢ZZ«c9E—\Õ}¨|ÿ*v®W¸›’Ö¡;\ÅUªº„)h²Ñ·¥\Øù\ä]M\ÊiNª“”\n+®\Ù\á\×e4NT’\î ]C-!„K\Éùd|ƒ\É\àztEú£\á8D»Ó›\Ñq|,¾\îO\ÆÀù¹\àŠıù\Ëµ_ÌŒ\Ö\Ğ^ 8Ê’›\ÓM\Ã\ÎfûWJ½Y|Ÿ\Å9b.–\ßÖ°L\È,v\í«\öN¡rD\Ç:	U¹R[\Ükú\é:\\=Ä?\Â]ºxLPM\n\ñ\Z\âÜ§\ÙC´\"9\ó›q/¼€\ç\çg–?®£\ö9ıÍ¶–ûWœ\ìîŸ”yM\Æ\å2^\Ç9<d\Ñ:ÿg8Z\ç$\İ\ĞK¢¿\Ò\õ?\ÜGYyœÁ‚$\'•[’eD0N!º_-\Ñq\÷HQœf)¡\è­\ğŠ.3\Ë(\'W‡)†(\"Zw ~e\Ä\÷«hï¶˜ÿ{b{\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002019 00000 n \n0000002152 00000 n \n0000001856 00000 n \n0000001723 00000 n \n0000000015 00000 n \n0000002064 00000 n \ntrailer\n<</ID [<180f1ce495d772a8fb7c91043abebc452045c67c8908bd43def4b86796f79202613b2eab33dbb68e83cc2131a38aa7c8d68b6dee59db05bfdf1d07337895270e><180f1ce495d772a8fb7c91043abebc452045c67c8908bd43def4b86796f79202613b2eab33dbb68e83cc2131a38aa7c8d68b6dee59db05bfdf1d07337895270e>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2203\n%%EOF\n'),(12,30,'VENDEDOR',2,'BV002-00000030','TecnologÃ­a gdani4l','dani.guerrero@tienda.com',2242.00,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1683>>stream\nxœ­X\İn\âF¾\ç)\ÎM%\"m&\óg«\ğni \àDZ)7.\ñfi³v~¤ªo¹Ï±Õ¾@\Ïl°Á¼j\"-œ\çû¾9>3_ZWa\ë\â½\0\á@ø©¥<0aZ@øĞ’¦-\Îx\Å¹\Ã}8“Ê‘>~j\Ã\Æş)}lµo:\ãß‚pt\İ\éœO~`\Â:¬\Ë\Î\Â?[A\Øú½\õ¥\à\÷z\×g\Ò=À•O\î¼0ø5z™\Å)Œ\Ò\è! {ŠAH\õ&\Ñú\Ù\ì!M\ŞÁ\õl¡r43\Ş[T\İxù”F\óK¸osq\ãœ#‘ø\àÿe?\Ç\Ù\çdÅ¦É‚­\â}>!-¡o˜\Ô\è^Á<Ur¯F\÷¶\Ç\ì½’²\ã\ZÏ¯£¹d¹‰3¿„¢\\\×5?¨«\áuv À]0;DŞ†ƒ„Æ¤0Z3-ÿ?	Áu\Ğ\r\Ç_ın\ç5wq\ÓFZ\ìx\ğ\êsy\Î\í\â%„#r„\Ím¥}¦\ğ¸‹\Â0\È\Ä\r\Ì[“\Ó0\ÇÃ”\É1r£)†\ÒsÂ¡Å„\âFC\"\öd‘D5%]p=ı‡¾¬„sKAD¾\ö¹¤O—[\ÊE&f®”ˆ$˜/ [Ÿ*\ÜŒv]Áx9\ãıP\Ì&\ñ¿Izß³û³Ëºl³¾\Ëp«[v/Z\Î\â9¬?­Z3cŠr]\Ç\Ü\ô3brEiqûü8‹4\ã^\Ã\ò>~\à!†`1\Ëfß—‡)…’TL[¨¶t.¸{!¹tAø—\Ò9.ApJµ\Z	7\É2~ˆ{sdi}{‚`‚½n\îÏ’:¾bÜ¯\İw’.\ì¾G\ÑcrdÓ˜:J”p\Ú;£\à8§q™¨£g\ñ\ò\è>%¦\ğvy;Œ§\Ëd<~‹\à\ñ3I\Ï+\éo<\Ê8\ó¸\ò)ı=,8µ\î`¶\Î\\*KAQø\"7©(°f¶\Åúµ	SB\É\í¦0¶ˆ\ñ¢\ó‚Ï&\ë‰R«|}nj–\Ì5\ã`gÏ½\Ã}f°ª$3 ¦ı½–a_Ëb>>,°+©…BQşR¯³_ì»¹3\Ùi*|\Ï¯UH\ì&¨\éˆ\Ïs²^0\éû£nÿ\ë\àT§\àr|y¼cj0p“SÕŒ\Üú§zFSÀ½“µhl\Ú=YKÿf4‡A³\ê²b4½KINaœ\Ò;³… Wk§1ˆB·ø\Î†\ÜdTcZ&\ÕÆ–Xc\ã,ûn\ÕÔªŠ\Ä<¥‘q/\Ì\Îê®¦–¦±{\n;\rµ\Ë\ïˆ\r¦u`)\Ñ\Øa¢\n\Z9Ê¨½Y6M \÷œ&0ù>Ÿ\á¬=™\ô`pwƒ\óvxUG™;<\'¥`x\Ç9µÀR\Ù\Ê\ä”\Ç\ßq^‡ŸG\ât|‡+šQªø8¶\ğ†û~^)E\ß\'\Ú4\ÊN¿²6›‚Tú\Ç\"7›‚T+Q\ØMaŠW“\ÛÍ·d—Y”}n5+û\rD)›€\äe¿)%[˜¼\ì70T\ö;\Õ\é†s†§+Z\æ\ÖÎ’\Ãƒi\ô\á”S[\Ôpû\Î\ê>`¦£\Z<(ùû]|MH5“½\ry\İDÅ~i?\öµ\ò,\ZR†\Û\ÖFS:,66*\ÅwL\Ó,\ÛÀvCb\Ç\õ#7Y1\ÚcWn®dJƒVšj‚\Ûg\ØÃ©[x?\áY\èX|¥9%¸\'k\×êº“W}p•–?\Úu¶¡•\ô\"k\Ù¥°›¡”‚\"\ËA‘\rf\á™MqÏ\İÀŠ\õ<\ì1«O^\İmL1ı@8;×—\'\Îc(\Â\Ã\àa\Ò`úš	\rRSc\Ş\öú:û2‡E\Ôel/\ö\Ã}\ä\ÔÊµ·ev5i*/\ÛCn-&\Z\å:d®»1\çÖ»4\Ùr2ˆaû½üØ›$\Ø\r‹\ë\Ğ ›³¬µ\ïP\î\È9•g\r¼\ÈU4[\íQV\äœ\è²*I!±\ê¤-GUJ\íˆ%\é	c\ÇúRŠˆ<O\'\ÃÁ%\ô†€›ş5}\é\öƒAˆv\÷¶3¦Aøhÿ\Ü€\óÁ9Ø‹‚ı\ã¶g‡Hc;R¶\ï\ÙV‡œVw?)\Ç\ñ*3ºHÎ¾/a¶ \Ó^\Ì#Ø¹˜„\Ò-!;tK™K\ğ©§+\É\é>\ï\r	\İd™=ÏŸbÈ\á!™>/PM\ñ\â9¬’\ô)š“œ\É\í ^\Â\ë\ë+Ë—\Ñ{Lş\È/|\ËÀ­Ö ¸G\rù\rW³xg\ğ”F\Ë\ìSœâ¬‘tCgı,¿E°Š\Ò²8…)I^”YÌ²Et	ƒ¢\Õ|6»G\n{Ÿ&}—z\Çºp\î˜Î¢Œ\\Aš&¢ˆh\ó;ı›(ı+~ZÍ£i¼=sş)\ì3Š\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002062 00000 n \n0000002195 00000 n \n0000001899 00000 n \n0000001766 00000 n \n0000000015 00000 n \n0000002107 00000 n \ntrailer\n<</ID [<985ae9718a33b3367a2b9df5d44c5907f23009a894fd9c78132a10b798b931c59d82a3f9020332dac0626d80c19019bd7411f74b954a88fab4e985f08bd1fdf2><985ae9718a33b3367a2b9df5d44c5907f23009a894fd9c78132a10b798b931c59d82a3f9020332dac0626d80c19019bd7411f74b954a88fab4e985f08bd1fdf2>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2246\n%%EOF\n'),(13,31,'COMPRADOR',NULL,'B001-00000031','Daniel Daniel Daniel','Daniel',448.40,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1632>>stream\nxœ­X\Ûn\ÛF}\×W\ÌKp\Ö{\å’~ª,+‰Z[R%:@\0¿°2“¨E…\ô(ú—ù>ù\ÎPK‰´)Yj¦\Æ\"\Ï9;7\Î\î\×\ÎE\Ø9{+@?u”Ö·L\ï:Â¬Ã™\'ü\Ë\r|\àL*#¼j\ËM\0\Ów{¿\Ê>wº×½é¯ƒpr\Õ\ë`\ğf\ö~<\ë±>;	ÿ\è\Â\Îo¯%P\Ò{“–\è°®]	¸\÷\È\à—\èqg0É¢»ù}BªS˜E+æ‹»,=…«E 2šYÿ5ª~¼ºÏ¢\å9\Üv¹¸=c\Ì$\Ò\0<\â—QşsœI\×l&l¿\ä² ,“\Z\İ+˜¯*\î\Õ\è\Ş\î”İ W@rB6\õƒA0šKæ“›8*(\Ê\ó<ûãº_\r\Â\\\à\Ã`\öˆ¼{%IaµfZşWƒ~8ı6\Z\ö{û\\¨-\Ú\Ê\Â\Ï<xÁ¹xÃ‹%*\0Ôˆ\"µ•˜2\às’Ò°\Üc\ÜÂ²3;\Ã3\Æa8£-†\Ò>\ó\Â\ĞÃ„”FK\"\ö¥ƒpF	Q\ÏH<?@\÷¡+k\ÑF/k!ˆ(\Ğ—t\õ¸-\ÊAy\Èd¬\Ç<Œ” ¸f„,\î|ª\ğ\"^t³\ç	Æ«	¯\è‡B6‹ÿM³\Ûnœßœ7%[x—º\é^F«E¼„\Úe\ß\Ã˜¨\\7	¸\r\÷c\òD\å\á\î›\Ã,\Ò2\Ë\Ûxş%‚»\É\"_|_\í§JRI\í ºÒœq\ïLr\éÎ•<,Ëƒ\Û&	\×\é*¾‹\öû>3²\ò|w†ı`†o2İ$5b<h\\wš%Åº\'\Ñ\ç\ôÀ¢¥`JTpº{“A-­¯\ñ\Î|®\ÊF\ó_múI‘\öU‰\çKHœI9*¼J\í¼BUk+(\ÎnS\Ôvx\í\ê\Ïm\'J|owÆ¾ú\Å[˜\Z\nxoŸuŞ‘XÁ¨N2\Ò\Ä\ó\n.^’F±\0o\Æg¼jÃ¥\ğ¢ü¥\ÖS|(Ş”½QÈSø\ğF…\Ä\âFMt¼_Ø£…\\fı\ép\Ò~\ëüg)\'À\Ä?¤Ç´:ZÍ„Á\Íhx¬g4E\Ô?Z‹\Æ\Ò\Õ\Ş\ÑZ†×“\ñ4lY]…MMrJ\ë\è”\Æ\Ø\Ù¹Z›\Ö \n\İ˜¹Éª\Ö0\ô˜T;˜¢\Ä\ê[g¯:K<*‰yJÜ‹0°br\ö4\İg°…ŠM\ë®![\ÌÂS¢\'°\ÃD4TQ/ù<…Ë‡,…\Ù\÷\å\'\ß\Ù\ìF®qú\r/š(\Ã)\Ã?Ì©…d¦¶”\Ù(ŸŸrŞ„\ï\"q<¾\Åü\nş‘]\ß\ÕI\Ù\õI…nÑ®k}(qf[Z\÷Hœ\Ù¤^\÷Ii·…)_[%Œ³\Û/©xÄŠ²\èÕ®\è·•l\âŠ~SIµ60®\è·0T\ô\Ï0\ês\r\Ç\Ì i\Ê5M“\Íx\Í\à]=F8S5–5\\¾gé‚ƒ\rªÁMK\ğ²‡o©\"\È\ã\ô®o\à\ã@¿´œ\â\õ\ñª’e)”‚r!\Ù\Ú(S\Û\Ö)¶…)\í–0Ä®m#wQ)Œ\ÖHm\Ë3\öDV2Ü¹k#iÿ\Ò\Ù!{\Ç>0|…ÿ\îJW+\n\è1Á\õh‡Dœµc•\Ã\Ñ\õüSıCÁ\İDa\\”‰³C\ë\à–0¥\İ¦Y\rŒ”\í1Ú–\ïjg<®ØŒ\Ã>\ó±lq\÷\äÛ†s‰røp\ö®Î\ÇP„¥)0Ôš	\rRS[~\êB\á–½_A\Ã@†¡\ÖúE¬l¿±\î³4Pa\Ú\Ù\ÚkvŸG·³\Çm‹ii-7n\å[jA\îC\åûW±«p%¸\Âm”´\İ)®R\Õ%I\á@“¾-\Å\Î\'/\èjRsR¤TXq\Í¿.£q”’tmj\é \\B\ÎÆ£s\è\ß\ô\Â\é¸?Œ\Â\ñŒ¬)ÀÁG\÷ß¡?!\ó™\àŠ=ù\Ë]´_Ì‰\Ö\Ğü__\ÉÍ‰¦\á\ç±\çWÊ¹i¼\Î\âœN.\ç‹\ï+X$d;\õe\ÏN¡r,\Ç\ö:	•·R[\Ûkú\é*X\ŞÇ?À]:HPM\n\ñ\n\â%¬\Ó\ì>Z’œ\ÙÍ¨\Ã\Ó\Ó\ËV\Ñ=ûœş\îNX\÷\ËÀ=+N\ó\n\÷LÊ¼&\ãb¯\â\î³h•Š3§sn\è%\Ñ_\é\êŸ\ÖQAg0\'\ÉI\å–d‘\'\Ñ9ŒRˆ\Ö\Ë\Å<:\ì)Š,%½\ê_Ñ…\Ã\Å|\å\ä\n\ò\Ğ<\ÅED\ëÑ¯£\ì\Ïø~½Œ\æ\ñn[ù\Æ\ÈK\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002011 00000 n \n0000002144 00000 n \n0000001848 00000 n \n0000001715 00000 n \n0000000015 00000 n \n0000002056 00000 n \ntrailer\n<</ID [<5d99ed73556721d80fce0244c1617fcb75b8c44c01e34225d057699200b654770fc6d6d9bec50777a4470d28ff2363fe621d6841781cbd1b71223e9a69985c2c><5d99ed73556721d80fce0244c1617fcb75b8c44c01e34225d057699200b654770fc6d6d9bec50777a4470d28ff2363fe621d6841781cbd1b71223e9a69985c2c>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2195\n%%EOF\n'),(14,31,'VENDEDOR',2,'BV002-00000031','TecnologÃ­a gdani4l','dani.guerrero@tienda.com',448.40,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1677>>stream\nxœ­X\İn\Û6¾\÷Sœ›2$EŠR®\æ8j\ë-±=[	P 7š£¦\Ş,Ë“\ò{\Ë>G/†¾ÀÎ¡%[Še\Ç*–\0µO#~\ß\Ç\ó§CşÕ¹;g\ï\r\á\ç\ã\ñS\Âû„0\ëp¦\áÿ\åšûp&-}üT†k&\öş){\èt¯{“_ƒp|\Õ\ë¼›~a\Êz¬\ÏN\Â?:A\Øù­\óW\É\ï—\ô®Ï¤!z,kŸ\Ü{f\ğK\ô<3g\Ñ}\nAşƒ\Î)L£%\òù}–\Â\Õ<‰PiÅŒ\÷U?^>f\Ñ\â\îº\\Ü€\Öú)€\0\ñQşsœIWl–&l\ï\ò	i	}Ã¤B\÷\n\æ9\÷*tow\Ân\Ğ+ 9!k\×x~Œ \Å%\ó\ÈMœù\Çu]\óãº]a.¸\r†aÈ»°W‚P˜F)¦\äÿ\'!¸\nú\á\ä\ëp\Ğ\ï\ís¡\â.n\ÚH\ëW¼¸\å\\¾\ã\ö\Ç„r„\ÍmGù\Ì\Ñ\àq’\Ò0\È\Ä\r,:\Ó\ã0´\ö0e\nŒ\Âh‹\á(¹¡i1¡ø¥\Ñ‚ˆ=Y@F	QOI\\\ÏGÿ¡/k\á\Æ\ÜRB‘¯|.\é\Ó\å\ÆÖƒ\ã\"3\×-%\"	\æ\È\â\Î\ç\Z·£‡]W0^\Íx‡~(f\Óø\ß4»\ë\Æù\İ\ÉyS¶Y\ße¸\Õ-H\÷2Z\Î\ã¬?\ö­Z3cŠr\Õ\Ä|9\ìg\Ä\äŠ\Ê\â\î»\Ã,\Ò0Œ{\Ëûx\ö%‚û‚dÏ¿/\÷S\nGR1m¡ºRŸq\÷Lr\é‚\ğ\ÏyX‚\à”j\r®\Óe|\í\'\ö<¦ee}wŠ`Š½n\ïN’j\ßa\Üo\Üwš%v\ß\ã\è!=°iLGTpºŸz\ã\à0§q™h¢\ç\ñ\ò\à>%¦\ğvy7Œg\Ët‘>|‹\à\á3I-j\éo<…\Ê8\ó¸\ãSú{XpÎºƒ\Ù:s©,]E\áIaRQ`\Íl‹\õ\rj¦‚R\Ømal\ã;E_m\Ö¥rŠ\õ…±¯ah%™\rcog/¼\Ã}f°ª$3 5SşNË°¯e\í0X‚µ\ÔB¡(©\×\Ù/\ö\İ\Ü†\ì8¾g\×*$v\Ôt@‡À\ç…9Z\Èe0\íO\ãş\à\ë\ğX§\à–r|y¼Cj0p“cÕŒ\Ü\ÇzFQÀ½£µ(l\Ê=Z\Ë\àz<š„A»\ê²b½KINi\Ò;³… W+\İ\Z\ÄA·øzCn2NkZ&-Œ-±:\Æ\ÆY\öİª¨U*‰yJ#\ãN˜\Õ]E-Ma\÷v\Z\êV§\r¦u`)\Ñ\Øa¢\n\Z9ª¨—\ó|–\Â\åS–\Â\ôûb³\ötz	\Ã\Ûkœ·Ã‹&\Ê\Â\á)\Ã;Ì©\ö”\ÚV¦g\àxü”\ó&ü\"\Ç\ãkag\î7\ğ\ìúE”]ŸT(\Ó*7ı\n\È\ÚlR\ëIa¶©\×}R\Úma\Ê\×V	S\Ø\í·d—Y}aµ+ú\rD%Û€E¿©¤Z˜¢\è70T\ô¯0\ê³\r\ç\ÏV´\Ìmœ$G+²\è9\Â§±$¨\à\ö5N\ê>`£\Z<&ù»=|MHA§7\ÍS\è—\öc¿P#ÿ¡’!]¸ie%C²±Q\'¾_\Ú\æ\Ø¦´[\Â;®\'¹	\Ë\ÚhÔ¦¹\ncOh%s(GÓ‰©!´\ö\İ2œ¸…\÷ƒEWš£B‹‡di	UÓ©«9´®wª~(²\ël#+\é\Ö:°%Ji·C©\ÄDVc\"[ŒÁ%2›\òø]¯\ã*Ö£°\Ç<,Y<9yM1\å\à\á(\ì]9Š¡\ËsOİ¾bBTÔ•wbmEhn˜VûE4\Ìck¥v‚}\à¸k¯\É464ijo\Ù}N-G\Çtº\\‡uc.¬oi¤\åd\Ã\ö{\õ±7Ij°W\Ó[°¬µ¿¢|%\çX5pR¨,i¶Ú¡¬\É9\Òeu’Rb\İI[º”\Æ\ÙJ\Ò\Æ\Î\ó•E–NG\Ãs\è\ß\ô\ÂÉ¨?†\áhJÖ„.\áŒúG\Ğ\r1#\Ï\ç`/vØ\ípcû½T\Õ\\\à„úú“²p¯²8§\Ë\Ó\Ùüû\æ	™\ö\Ê`Á«\ËH¨\Ü²}7“…Ÿz¹#9\İ\á½!¡Ÿ.\ó§\ÅcùÜ§³§Õ¤/!^À*\Í£É™\Ş{\á9¼¼¼°üi=²‡\ô\÷\â’w¿<\Ä*\÷\èû†Œ‹y¼ŒsxÌ¢eş9\Îp¾\ÎIº¡—D§\Ëo¬¢,‚<\Î`F’“\Ê#\É<O¢s¦­\óYt\Ø=R\Ø;4\é»\Ì1o\é\Âic6rryh–bˆ\"¢-\î\ñ¯£\ì\Ïøqµˆf\ñ\öœù\É1Z\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002056 00000 n \n0000002189 00000 n \n0000001893 00000 n \n0000001760 00000 n \n0000000015 00000 n \n0000002101 00000 n \ntrailer\n<</ID [<92e98d30cdb6e151fb43d41deadf6430d213fef4872f3ecfa7161787f9e7d284d42f80dfe43bb1ebb570ad269b151bb51cea0f862c49e4eeba3c333fc8c331f5><92e98d30cdb6e151fb43d41deadf6430d213fef4872f3ecfa7161787f9e7d284d42f80dfe43bb1ebb570ad269b151bb51cea0f862c49e4eeba3c333fc8c331f5>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2240\n%%EOF\n'),(15,32,'COMPRADOR',NULL,'B001-00000032','Daniel Daniel Daniel','Daniel',88.50,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1602>>stream\nxœ­X\Ín\ÛF¾\ë)\æR@\ì\õşrIŸª\ÈJ\âÖ–T‹	ÀVfµ¢¨²\r}\Ë<GE^ 3\ÔR\"eJƒJ€É±¸\ß|;œÙ¯7a\çü­\0a ü\ÜQ>X\ß2- ¼\ïH³g\ñ/7<\ğ3©Œ\ğª-7Ü¾\ÛûS\ö\Ğ\é\Ş\ôn„\ã\ë^\0ƒ³\Éû\Ñ&¬\Çú\ì$ü£3;¿u¾–úƒR½0iI=–Àµ+\÷ü=\Í\â\ÆYtŸ\Â _\Å ¤:…I´€«|vŸ¥§p=K¢ªŒf\ÖMU?^¬²h~w].\îNÀs†Š4À\ß\0Oøc”ÿ\ç_\Ò%›¦	[\Æ/\õ	Y(,“\Z\Í+˜¯*\æ\Õh\Ş\î-û€V\É	\Ùx\Ö\Z`Áh.™Of\â,¨ (\Ï\ó\ì;\ê\Í\èz\ö\àr\0Ã°GÊ»°—‚\ĞVk¦\åÿGap=è‡·ß†Wı\Ş>jA›¶²°À\ßp.\Îx\ñQ²p€(B[\é€)>\÷ )\Ë=\Æ-\Ì;“\ã0Œ\ñ1b†\Úb(\í3!-&” ZBb_:\'”\õˆ\ôÀ\ó4š²\æm´²‚:\à’®·E:(5\ë1\Ï#%®Y !‹;Ÿk\nx\á/z\Ø\ó\ãÕ€W\ô!—M\â\Ó\ì®\çw\'MÁV`Ã­nAº—\ÑbÏ¡vÙ·xM\0•\ë&—Ã«ıŠ±y¢²¸{vX‹´\İß \åm<ıÁ}ƒd–Ï¾/\ö«JRJm¡º\Ò;\çŞ¹\ä\Ò\Ã}!\Õa\n˜\Ü6Q¸I\ñ}´_±\ï3#+\ë»¬¬x\ãÁ\ğ\î\ä R(Æƒ\Æ}§YR\ì{=¤6-S¢‚\Óı\Ôj\Ñh}Op\æsP4úÿj]OŠ°\÷(K<_@\âDŠQ\áUr\ç\ÊZ[Aqr[˜\"§°\Âk—Nh³T\âx½\Ş	û\òa:hH\à½u\ÖYGb#;\É,HC»\\¼$b>Œk¼jÁ%\÷\"	üR\é)nŠ7eo²\ãX~¼f!1¹‘\ÓŸ\öh\"—ƒIÿ\öjÜ¿ú6<\Ö(øÏ’N€\rˆˆ\r:iu4›1ƒÃ«c-£É£ş\Ñ\\4¦®\ö\æru3İ†-³« £)¢‰N)\Ò\è;»… Sk\Ó\ZD¡Y³…!3Y\Õ\Z†–Iµ…)R¬±1V\ñªÓ¸\åÀ£D‘§\ÔÀ½p+:gO\ÓsK¨X—nS1\ò³0 Ã”h	¬0Qu\0U\Ô0\ÎW³\ÅC¶³¬C\'«û‡Áµ°T›*\è“s|Íœr\Ş\ï,~<¼Axl\ë\ğvş\È\â\îÒ¡,\îDB·¨Êµr“8±-H­H$NlROï¤”\ÛÂ”o§\Æ\É\í·T,±¢\Ìm\'µ\Ë\í\rD%Û€¸\Ü\ŞÀT\"­\rŒ\Ë\í\r\å\öF½}\áœ\âSS3kš\Z˜Ñ’Á»,zŠ°uj\Ì\ÊyÜ¾g\é‚ı²Á\Ù$xYª\×\n\ğ¨W&…M\í(ú\ÒvŠ*\×?’0\ÄÊ’\'…B²‘‘¥¶­#lS\Ê-aH»¶Œ\Ü:¥Zc j[\Î5N\Ø\ãX\Ép>\×FÒ”\Ò\à\Ø+\ö}d\Ø\Ş\nÿ\'œ=ùV+\ò\ç\ñ¾EµÃ“\Ã\Î\ê\Ôüs\×^\Ø:ib‡\ĞÚ¹%L)·„©8FV#e{Tm\Ë7²v+\ÖM¯\Ï|\ÌZœ‘|\ÛpúP¶8\Â\Ş\õÅ‘M’\ğ±\ntµfBƒ\ÔT•_¸Z¬]­(®\ö2hh»\ĞÕ¾¿\ë\ê36(,uMu¶\ö\İg\ĞM\Ã\Âq–s.-¥ùÚªœ\\K%\ß\İT~»\nW‚+œ•¤u\èqUUÂ‘*h²\æ·Q±µ\Éu5*\Ç©®¤dX1\Í¿N£±’\ô\Íµh.\'£\áŒú\ï\é\\\r>\Ñ\İú£!~.8‡b\Ò~9ûE\÷g\ru\õÅ¡”\\ŸS\Z.°ûÚ½RŒ\İ\Æ\Ë,\Î\é<r:û¾€YBb1\Ï#\Ø9ßƒ\Êa\Ûw\Ø\ç(”\ÎJY,e¯Qè§‹üq¾Š!„ûtú˜ ›\â\ÄsX¦\Ù*šÉ‡a/¼€\ç\çg–?.¢{Hw\ç¦ûi\à$Š=º\ÂIH™\×h¼™Å‹8‡U-\ò\Ïq6»Os\"f\è%\Ñ_\é\âŸ–QAg0%\ÊI\å‘d–\'\ÑSˆ–\ó\Ù4:l)Šs)…%Ay¯\ñ\Â^b:‹r2Yhš¢‹\"R\ë\Æo¢\ì\ÏxµœG\Óx;,ş‡\ö\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000001981 00000 n \n0000002114 00000 n \n0000001818 00000 n \n0000001685 00000 n \n0000000015 00000 n \n0000002026 00000 n \ntrailer\n<</ID [<672377a572025a60eff8c8f972973f45f759ba4eefff1495007040996aab3fc4456369aa731fca6bcb6a32ac3beddd6be2f998b2d44e88cf983ceb2e2b071ee6><672377a572025a60eff8c8f972973f45f759ba4eefff1495007040996aab3fc4456369aa731fca6bcb6a32ac3beddd6be2f998b2d44e88cf983ceb2e2b071ee6>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2165\n%%EOF\n'),(16,32,'VENDEDOR',3,'BV003-00000032','Tienda de Daniel','Daniel',88.50,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1635>>stream\nxœ­X\İn\ÚH¾\ç)\Î\ÍJDJ&\ó\ë±sµ”Ğ–\İ\Ø\àVª”/qSv1¦6I¤Õ¾eŸc/V}=g°Á€!¸\ÚD*œ\Æ\ó}Ÿ\Ïßœ™¯­7a\ë\ò­\0a ü\ÜR>X\ß2- |hI³g^\ğ_nx\àgRà§¶\Üp\÷\î\àŸ²\ÇVû¶s\÷k/\İtº=\è]Œ\ßG0f\Öeg\á­^\Øú­\õµ\äJz/`\Ò=–À[Ÿ\Üyf\ğK\ô<3e\ÑC\n½|ƒ\ê\Æ\Ñúù\ô!K\Ï\áfšDG¨Œf\ÖªÏ—Y4»‚û6\÷g`Œ¹@\"\r\ğ7À3ş1\Ê\ó/\é‚MÒ„-\â}>!a`™\Ô\è^Á|Uq¯F\÷¶\ï\Ø\ô\nHN\ÈÆ³~P#Fs\É|rgAEyg<Po†7½°\×=ø\Ø„\"o\ÃA	BcRX­™–ÿŸ„\ŞM¯\Ş}\ô»C.\Ô\ÜÃ—¶\Òy`Çƒo>r®.¸ûQ²‚pDp¹­tÀ”Ÿ{”†E&na\Ö\ZŸ†aŒ)S`FS¥}\æ!„¡Å„”FC\"\öeQ%\ÄvJz\àùú}¹n\Ì--:\à’>=n]=(™˜y>)I°@@·>op0z\Ø\ó\ãÕŒW\ôC1\Çÿ¦\Ù};\Î\ïÏ®\ê²\Ía\ÃWİ€´¯£ù4Á\ê\ãĞª3¦(\×u\Ì×ƒşaF\ì@¨,n_g‘–a\ÜkX\ŞÆ“/<\Ä\ĞK¦ù\ôûü0¥P’ŠiÕ–\Ş%\÷.%—¶\æ+©KœR­F\Âm:¢\ÃÄ¾ÏŒ¬¬o±Œ±×zƒû³£¤&PŒµ\ïf‰{\ïQ\ô˜yiL%*8\íOQ\ï8§\õ˜¨£§\ñü\è{JL\á\Í\ò\âyÒ¸—G7º8\ó¹\n(ù},7µ\ê_®\Ê<*J!QvR˜TX1›R}„š„­ vSWÂ¸£\è¢\Ü£\Éz¢ÔªX_‡Ú…Ñ’Q\Ó/\ö\õ\Â;<`kJ2\Ò0\ì5·)\Å|X`n%\nEøK\Î}q;sg²\ÓT¾^©\ØKP\ÓŸ\öd!×½q\÷®?\ê\ö¿\rNu\nşg)\'À\Ç?¦G19UÍˆÁ‡AÿT\Ïh\n¸²\rC{\'k\éß†wa¯Yu91švR’SZ\'§4\Æ\În \È\Õ\Ú4Q\è–Àl`\ÈMV5†¡eRm`\\‰mc¬\åvVM\ÊR¡H\ÌS\Z\÷\ÂÀÜ¤\îijh\Z{§p³P\ÛTœ¼\Æt,0%z;\ÌQTAG5Œ\ó\åtşX‡]x¶@\'¯û\ÇÁµ°Ô›*\è\ãK\Ü\Ü\Î9¯ƒ/<~:¼AxP·\á\íü‰Í½(‡²¹“m¥`PY™MA¶šDR˜MA¶\Ë;)\í¦0\å\îT\Âv\óWrK¬,k»°š\Õ\ö\Z¢’M@Š\Ú^\ÃT2­	LQ\Ûkª\íŒ\í†s—Ÿ4;×‹\ÃƒwY\ô\á S[T\óøú\Ç\ñ\00\ÍQ\r…‚ıV½\"4K\Òêº¡‰ı\Òû¸/Ô¯¤bH¾³¶šr!Y\Û(w‘¦)¶†)\í†0Ä\ë	F®£²2\Zc µ-«\Â8Y\É66e\èTT\Ù>{\Ç>2œª…ÿuW\Ú‘EB]w²ª¬P\ç\æ‡\"»\nÁ&²’vªÆ-QJ»J%&²\Z\Ù`\Ø-1Ù–G\ì\ÂØ«X\r¼>\ó±b\ñt\ä\×]¶”\ã\r„Ã°ssu\âÀ…\"|ìƒ˜3x²4\Z¤¦¦¼k±Šµ¢~qPD\ÍÔ…±\öı\İX9Ñƒ\ò\ÜM˜Áv&\í\Ö{È§å¼¢A\ÈUT\×\æÌ¹–\æVN1l¾W{•dv\Í\â\ZS–•\ö\Ê9§ò¬€“BeI³\ñ\Ğå–œ]¶MRJ\ÜvÒ†c[J\í\\%\é	\ë†\öJ~ˆ\"I\Ç\ÃÁ»\ï\éb>Ñ·!t‡\Ü\Ì/\ç\àüû\Çfßƒ\Öu4¥\\s¥†œ;w?)\ë\î\âE\çt!:™~Ÿ\Ã4!\Ó±g\ì\\0Bå¶ºm,$Ô»•\ät/\÷Š„n:ÏŸf\Ë\ò\'xH\'O	ªI!C<ƒEš-£\Ét\Â+xyyaù\Ó<Z²\Ç\ô\÷\â\â\ö°<šj\rŠûXx¯\Éx3\çq\Ë,š\çŸ\ãlú\æ$\İ\ĞI¢¿\Òù?,¢,‚<\Î`B’“\Ê#\É4O¢+¤-f\ÓIt\Ü=R¸{1xL\Ù\×t\áp1™F9¹‚<4I1D\Ñw\ó·Q\ög¼\\Ì¢I¼9=şA#e\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002014 00000 n \n0000002147 00000 n \n0000001851 00000 n \n0000001718 00000 n \n0000000015 00000 n \n0000002059 00000 n \ntrailer\n<</ID [<e1c89404e8c4d15a0b38f8ce09236558e228e0adbd509f4ceefd06a5b183f09bd9721b5f31afc05da08ed6806c969caae451ad426b4944a8a0cd6b7e5cc9d4fd><e1c89404e8c4d15a0b38f8ce09236558e228e0adbd509f4ceefd06a5b183f09bd9721b5f31afc05da08ed6806c969caae451ad426b4944a8a0cd6b7e5cc9d4fd>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2198\n%%EOF\n'),(17,33,'COMPRADOR',NULL,'B001-00000033','Albertito Perez Chavez','sotido5607@divahd.com',424.80,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1644>>stream\nxœ­X\Ín\ã6¾û)\æRÀ†¤(RÊ©£M\İ&¶k+\ÈE\ëhw\İZ–Wr`Ñ·\Ü\ç\è¡\Ø\èŒL\ÙR\";Ö¢	yb\ñ›\ó\Ç~\é\\†\ów„\áÇ\ã\ñSÂ‡„0\ëp\æ\Â3ş\å.\÷=\àL:®\ô\ñ©w}˜\\\ïı*û\Ô\é\Ş\ö&¿\áø¦\× 8›ş2\ZÃ”\õXŸ„v‚°\ó{\çK©\ß/\ÕkŸIC\ê°®=	¸\÷\Ä\à\×\èig0Î¢‡‚|ƒ\Î)L£%\òùC–\Â\Í<‰¨r3\Ş[ªú\ñrE‹¸\ïrq®ë¡\"\ğ7À~\å?\Çù\çt\Åfi\ÂV\ñk}B\n}Ã¤B\ó\n\æ9\ó*4ow\Â\î\Ğ* 9!»\Úx~Œ \Å%\ó\ÈLœùGkm~\ÜQ—£› \ìÁU\0\ïƒa\Ø#\å]\ØKA(\n£S\òÿ£\Üıp\òm8\è\÷\ö™P	Ú´‘…^X\ğ’sqÆ‹Ç©\0`#Š\Ğv”\Ï<®!)\Ã5\ã\éq®\ëa\ÄX+´\Åp”\Ç4B¸´˜PüRh	AŠ=i!¬PB\Ô#Rƒ\ö|4š²\æm´²‚ù\Êç’š›\"š\\£™\Ö\àJ	‚+\æK\È\â\ÎÇš^ø‹^\ÖZ0^\rx‡~\Èe\Óø\ß4»\ï\Æùı\ÉES°¾f¸\ÕH··øg\ëù:…qœ\Å_¡ÿ9zŠ¿\î[¾¡€¡\ÊU…«\á`¿j¬DZTw\Ïk‘†a\04hy\Ï>G\ğC\Ì\óù\÷\å~•Â‘”T;¨®4\ç\\ŸK.5HqÁ\Ía\n˜ \Ü4Q¸M—\ñC´_±\ç1WV\Öw§X¦X\ó\ÆÁ\ğş\ä R\×w\÷\÷fI±\ïq\ô)=°i)˜#*8\İ?z\ã \ÆSøgw|ŠG3À\ÙT”\"\ğ5\å‰\ö$$V¤(º’=o€PŞš\nŠ•\Û\ÂY…5^\Ù´B›\õ¤\à\Íz+\ì\Ë`|…)¿!…\÷VZk‰9Œ\ì$3 ]‚x™\Ã\Å1\é:\ÌÇ—q®–\\r/’À_*>Å‡\â¬\ì\rCv\ß+€7,$¦7r:ÀC\àû\ÂM\ä*˜\ö\'ƒq\ğmx¬Q\ğŸ%[\ïtS\Î\Ñl\Æî†ƒc-£È£\Ş\Ñ\\¦®\ÒGsÜG“°evdE4\Ñ)¥£C\Z}gvdj\å¶q\Ğ,¾»ƒ!3§5-“\Î¦H±:\Æ\ÖX\Åa§pË¾¦D‘§\ÔÂ½r+zg­\è=K¨°¥»b\ä-fa@‹)\ÑXa¢\n\êª¨·\éc\Ãu”`\ïûmµ\ÏR\Z»¸\ZšZs[•\ä\n\ï°F%$sk™ƒ\ğø)\çMø\Ö\Çã»¢\è€\ëøÈ²dÍ·YR\Ö|b¡Z\ëZJ¬\Ø¤V;+¶©g}R\Êma\ÊC«„±rû-KŒ(S\ŞJ\íR~Q‰Á6 6\å·0•PkcS~C)ÿ£\Ş\ÕpŒLŠº\\·©¯­\\g\ÑS„UcJP)À\íkClk\r-ş\ë\n¾QHA§“¾Aú¥\í¨ŠÿP\Æ-C®\ÉVFšÊ´±-L)·„!\í\Ê0r\ç•BhªM9\ñXag%\Ã\É]¹’\æ—\Ï\Ø5{Ï°\í\ŞO8•r®rÈ¡\Ç8WÓ„D:k\×*‡½«Õ©\÷C\Î\İxa\ç\\¤‰Ck\ç–0¥\Ü¦\âYuŒ”\í1Pµ)Oj+¼t®\Ø4\Ã\ó0mqv\òLÃ½D\Ùú@8\n{7G6cH\Â\Ã\Ô\èjÅ„©¨,¿ruÁÀå†¹j?ƒ†v]­\ä+_¿ÁÁy\ÂP;…agj\Ç\ì>‹n;C\õi)-6f\å\ä[*A\öC\åû7±«p%¸ƒC”4\İ2®ªªS8R…M6ü¶*v6y¥®F\å8#Õ•”+¦\Ù\á\×i4¶R’Ş a¡\Â\ät4¼€ş]/œŒúƒ`¦\ğ>\ÃÁ\æ\Ğ\rÁ\ã\ç›»b=@{E‹h\\jı‹»+¹¹\Ît¹Àf\ì\å“n¯²8§k\Ë\Ùüû\æ	‰Å¾ˆ\à\Å5 T\î\äØ¾;AKÁ§\Üvƒu\í-\nıt™?.\Ö1\ä\ğ\Îd“B¼„x«4[G¢3½\ö\Âx~~fù\ã2Z³O\é{½ºŸ«\Ø\È;8.9\î[4.\ç\ñ2\ÎaE\Ëücœ\ÍÒœH zI\ô5]şÁ*\Ê\"È±Ñ\å¤\òJ2Ï“\è†)D«\Å|6\Å\õ•#:\ç\ß\à…\Ål\åd\n²\Ğ,EE¤\ÖŞ \ßF\Ù_\ñzµˆf\ñn¢ü3\Ä\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002023 00000 n \n0000002156 00000 n \n0000001860 00000 n \n0000001727 00000 n \n0000000015 00000 n \n0000002068 00000 n \ntrailer\n<</ID [<df38287ad65e8b7612cf6dc5fae0c41375399dc9d765bdd8980627714d1a00da95d7e8d641dd2c0c7de11ffce76e8677e8a4273b2aba21b11c548614abe4020f><df38287ad65e8b7612cf6dc5fae0c41375399dc9d765bdd8980627714d1a00da95d7e8d641dd2c0c7de11ffce76e8677e8a4273b2aba21b11c548614abe4020f>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2207\n%%EOF\n'),(18,33,'VENDEDOR',2,'BV002-00000033','TecnologÃ­a gdani4l','dani.guerrero@tienda.com',424.80,'2026-06-28 22:37:06',_binary '%PDF-1.7\n%\â\ã\Ï\Ó\n5 0 obj\n<</Filter/FlateDecode/Length 1681>>stream\nxœ­X\İN\ãF¾\ÏSœ›JA‚af<\öŒ¹j^š’”¤J\Üxƒ—MÇ©@Z\õ-\÷9\ö¢\Ú\è9;±Á	\ñª x¾\ï\óù›3\ów\ç<\ìœ~ \\?u\Úh¦„	a\Ö\áÌ…ü\É]\î\àL:®\ô\ñSi\îúps¹\ó_\Ùc§{İ»ù-\ÇW½~\0Á\É\ä—\Ñ&¬\Çú\ì(ü³„\ß;—ü~I\ïùLj¢GÀ¸\öIÀ½g¿FÏ³8ƒq=¤\ä«„ta-`\Ï²\ô®fI´‡\ÊUL›\÷¨ú\ñb•E\ó3¸\ïrq®\ë ‘ø\àÿ\å?\Çù\çtÉ¦iÂ–\ñ[>!-¡¯™T\è^ÁŒSq¯B\÷vo\Ø-z$\'d\×\Ó\Æo€£¸d†\ÜÄ™_Aq<\Ï\Ó?¨\ó\ÑU\ö\à\"€»`\öˆ¼;%…I¡•bJş‚« \Ş|ú½].T\ÜÃ—\Ö\Òz\à•\Ï\ï8—\'\Ü~9Naas\ÛQ>s\\0Üƒ¤442q\r\ó\Î\ä0\×5˜2Fa´\Åp”aB¸´˜Pü\Òh	A\ÄF…QB\ÔS\Ò\Ïø\è?\ôe-Ü˜[J\"\ò•\Ï%}z\\\Ûzp<dB`\æp¥D$Á|Y\ÜùT#\à6`\ô°\ç	Æ«\ï\Ğ\Ålÿ›f\÷\İ8¿?:k\Ê6‹\á{_u\Ò\í\Í?\Æ\Ùj¶Jag\ñ—]\ë\ÖÜ˜¤\\5q_»9±y¢²¸{²ŸEj†‘o`ùO?G\ğC\Ì\ò\Ù\÷\ÅnJ\áH*§-TW\êS\îJ.=\âŒ\ëı§dkp.\â‡h7±1Ì••\õ\İ	\ö‚	v»q0¼?\ÚK\êú\ã~\ã{§Yb\ß{=¦{^\Z“\Çœ\î½q°ŸS{L4Q†³x±\÷=%&\ñvy7Œ§‹t>~‹\à\ñ!Z\ÌÔ¼V\0\Ú(TÆ™\áO`°\äœu³•\æQazŠÂ“Â¤²ÀªÙ–\ë; \Ô(t¥°\Û\Â\Ø2\Æ]E%_m\Ö¥rŠ\õ…±«e¸J2W4ôŒ½½\ğ\÷™Æª’Lƒt™\ò\ß4\r»1»\ó\ña%XK-Š\"ğ›ºı\Å\îÎ½a\ÈS\á¼V!±Ÿ ¦=:>/\ôÁB.‚Iÿf0\î¾u\nş±”\ã\ã\Ğc\ö©ÁÀQLU3fp;\êE7kQ\Ø2”w°–Á\õxt\íªËŠQ´›’œ\Ò:8¥1vzA®Vnk\İ\â»[r“vZ\Ã\Ğ2\élal‰\Õ16Î²»«¢V¥©P$\æ)\ro\ÂÀ\ì´\î)ji\n»§0\ë-£\â\ä\r¦u`)\Ñ\Øa\ö¢\n\Z:ª¨\×\éS\Ãe”\à´ıu¹šMSYp14\î.()f?£\ØQj/29aø1\çMøE\Çw…¹\ëø¨²`\Ï/ª¤\ìù¤B\éV™\éW@\Öf[Z\ïH\n³-H½\ê“\ÒnSnZ%La·%»DË²\ä«]\Éo *9\Ø¤(ù\rL%\Õ\ÚÀ%¿¡’…QŸl8gx¶¢e^\ã9Z2¸Ì¢\ç\'œÆ’ V€¯\ï\â¤\î\æ9ªÁc’ÿ¶ƒ¯	©\"\È\ã\ò¦iŠ}\Óû\Ø_¨ÿPÉ.|i¥%C²±Q\'\î.mslS\Ú-aˆ\×ŒÜ„em´\Æ@j]\\…±#´’9\n”\ãÒ‰©!´v\É\î\Î\Û\Âü„\ç }Ñ•ú \Ğ\â!YZB\Õt\êj­§\ÍEv‚md%\í`­[¢”v;”JLd5&²\Å\\b ³.ß…\ñ:®b=f°d\ñ\Üdš.bÊ±\ÂQØ»:;pC\ËsOİ¾bBTÔ•\ß\ÄÚŠp¹f®\Ú-¢a\Z\ÃX+ù&\Ø{ûX\õ\öš\ÌÅ†&um—\İ\å\Ôrq|Ag\ËuX7\æ\Üú–ZN1l¯>\ö.I\rv\Ã\â¹4¿,k\í¯(_\É9”g\rœ*Kš­‡\ŞP\Ö\ä\è²:I)±\î¤-G]J\ãl%\é	m§ùJ‚ˆ\"K\'£\á\ôo{\áÍ¨?†\áhwÁ`\Öƒşh†Ÿ\nœ\ö\ì½À\ÛÓµ±3£¶\í\Íql³³7ª.8œ¾ş¤¼‰—Yœ\Ó\Í\ét\ö}³„L{[0\à\ÕM$T®Ù®k\ÉB‚OÜ‘œ.\ğŞ‘\ĞOù\Ó|Cş\é\ô)A5)\Äˆ\ç°L³U4\'9“\Ûa/<ƒ——–?-¢{L?7¼»e\àùU)p¸¡\r\ö\ç³x\ç°Ê¢Eş)\ÎfiN\"\Ğ\r½$ú’.¾E°Œ²rœ¼§$9©<’\Ì\ò$:ƒa\n\Ñr>›Fû\İ#…½@“¾\Çı.5¦³(\'W‡¦)†(\"\Ú\âÿ:\ÊşŠW\Ëy4·G\Ìÿ\0\çş1\n\nendstream\nendobj\n4 0 obj\n<</Contents 5 0 R/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<</Font<</F1 6 0 R>>>>/TrimBox[0 0 595 842]/Type/Page>>\nendobj\n3 0 obj\n<</CreationDate(D:20260628223705-05\'00\')/ModDate(D:20260628223705-05\'00\')/Producer(iText® Core 8.0.5 \\(AGPL version\\) ©2000-2024 Apryse Group NV)>>\nendobj\n1 0 obj\n<</Pages 2 0 R/Type/Catalog>>\nendobj\n6 0 obj\n<</BaseFont/Helvetica/Encoding/WinAnsiEncoding/Subtype/Type1/Type/Font>>\nendobj\n2 0 obj\n<</Count 1/Kids[4 0 R]/Type/Pages>>\nendobj\nxref\n0 7\n0000000000 65535 f \n0000002060 00000 n \n0000002193 00000 n \n0000001897 00000 n \n0000001764 00000 n \n0000000015 00000 n \n0000002105 00000 n \ntrailer\n<</ID [<7274e7138931cf46d7688c89d92741d6b871af32f2932625bd1611f1510b9b6724b37d8bb15bfdb9af31e898596e746591d910441d1c22f2e1bc5d22f3f94402><7274e7138931cf46d7688c89d92741d6b871af32f2932625bd1611f1510b9b6724b37d8bb15bfdb9af31e898596e746591d910441d1c22f2e1bc5d22f3f94402>]/Info 3 0 R/Root 1 0 R/Size 7>>\n%iText-Core-8.0.5\nstartxref\n2244\n%%EOF\n');
/*!40000 ALTER TABLE `boleta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `carrito`
--

DROP TABLE IF EXISTS `carrito`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `carrito` (
  `id_carrito` int NOT NULL AUTO_INCREMENT,
  `id_comprador` int NOT NULL,
  `fecha_creacion` datetime DEFAULT CURRENT_TIMESTAMP,
  `estado` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_carrito`),
  KEY `id_comprador` (`id_comprador`),
  CONSTRAINT `carrito_ibfk_1` FOREIGN KEY (`id_comprador`) REFERENCES `comprador` (`id_comprador`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `carrito`
--

LOCK TABLES `carrito` WRITE;
/*!40000 ALTER TABLE `carrito` DISABLE KEYS */;
INSERT INTO `carrito` VALUES (2,5,'2026-06-24 03:02:34','ACTIVO'),(28,8,'2026-06-24 11:27:29','ACTIVO'),(29,9,'2026-06-24 11:40:26','ACTIVO'),(30,10,'2026-06-27 21:06:47','ACTIVO'),(31,11,'2026-06-28 18:56:32','ACTIVO'),(32,12,'2026-06-28 22:12:48','ACTIVO'),(33,13,'2026-06-28 22:27:46','ACTIVO');
/*!40000 ALTER TABLE `carrito` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `id_categoria` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_categoria`),
  UNIQUE KEY `nombre` (`nombre`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (1,'TecnologÃ­a','Equipos de cÃ³mputo, componentes, smartphones y accesorios electrÃ³nicos.'),(2,'Electrohogar','ElectrodomÃ©sticos y dispositivos inteligentes para el hogar.'),(3,'Moda','Prendas de vestir, calzado y accesorios de Ãºltima tendencia.'),(4,'Cocina','Cocina'),(5,'Cuidado personal','ArtÃ­culos de aseo personal'),(6,'Mascotas','Alimentos, juguetes, camas, accesorios y productos de higiene para mascotas.'),(7,'Deportes y Fitness','Equipamiento deportivo, ropa deportiva, bicicletas y accesorios para entrenamiento.'),(8,'Oficina','Escritorios, sillas, impresoras, monitores y accesorios para oficina.');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `comprador`
--

DROP TABLE IF EXISTS `comprador`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `comprador` (
  `id_comprador` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  PRIMARY KEY (`id_comprador`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `comprador_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `comprador`
--

LOCK TABLES `comprador` WRITE;
/*!40000 ALTER TABLE `comprador` DISABLE KEYS */;
INSERT INTO `comprador` VALUES (5,9),(6,10),(7,11),(8,12),(9,13),(10,14),(11,15),(12,16),(13,17);
/*!40000 ALTER TABLE `comprador` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_carrito`
--

DROP TABLE IF EXISTS `detalle_carrito`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_carrito` (
  `id_detalle_carrito` int NOT NULL AUTO_INCREMENT,
  `id_carrito` int NOT NULL,
  `id_producto` int NOT NULL,
  `cantidad` int NOT NULL,
  `subtotal` decimal(38,2) NOT NULL,
  PRIMARY KEY (`id_detalle_carrito`),
  KEY `id_carrito` (`id_carrito`),
  KEY `id_producto` (`id_producto`),
  CONSTRAINT `detalle_carrito_ibfk_1` FOREIGN KEY (`id_carrito`) REFERENCES `carrito` (`id_carrito`),
  CONSTRAINT `detalle_carrito_ibfk_2` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_carrito`
--

LOCK TABLES `detalle_carrito` WRITE;
/*!40000 ALTER TABLE `detalle_carrito` DISABLE KEYS */;
/*!40000 ALTER TABLE `detalle_carrito` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_pedido`
--

DROP TABLE IF EXISTS `detalle_pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_pedido` (
  `id_detalle_pedido` int NOT NULL AUTO_INCREMENT,
  `id_pedido` int NOT NULL,
  `id_producto` int NOT NULL,
  `cantidad` int NOT NULL,
  `precio_unitario` decimal(10,2) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_detalle_pedido`),
  KEY `id_pedido` (`id_pedido`),
  KEY `id_producto` (`id_producto`),
  CONSTRAINT `detalle_pedido_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedido` (`id_pedido`),
  CONSTRAINT `detalle_pedido_ibfk_2` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_pedido`
--

LOCK TABLES `detalle_pedido` WRITE;
/*!40000 ALTER TABLE `detalle_pedido` DISABLE KEYS */;
INSERT INTO `detalle_pedido` VALUES (1,1,9,1,210.00,210.00),(2,2,9,2,210.00,420.00),(3,3,9,2,210.00,420.00),(4,4,12,1,10.00,10.00),(5,5,12,1,10.00,10.00),(6,6,12,1,10.00,10.00),(7,7,12,1,10.00,10.00),(8,8,12,1,10.00,10.00),(9,9,3,10,250.00,2500.00),(10,10,3,10,250.00,2500.00),(11,11,9,1,210.00,210.00),(12,12,1,1,4500.00,4500.00),(13,13,1,1,4500.00,4500.00),(14,14,1,1,4500.00,4500.00),(15,15,1,1,4500.00,4500.00),(16,16,1,1,4500.00,4500.00),(17,17,1,1,4500.00,4500.00),(18,18,1,1,4500.00,4500.00),(19,19,1,1,4500.00,4500.00),(20,20,1,1,4500.00,4500.00),(21,21,1,1,4500.00,4500.00),(22,22,1,1,4500.00,4500.00),(23,23,1,1,4500.00,4500.00),(24,24,1,1,4500.00,4500.00),(25,25,1,1,4500.00,4500.00),(26,26,1,1,4500.00,4500.00),(27,27,1,1,4500.00,4500.00),(28,28,1,1,4500.00,4500.00),(29,29,1,1,4500.00,4500.00),(30,30,8,5,380.00,1900.00),(31,31,8,1,380.00,380.00),(32,32,16,5,15.00,75.00),(33,33,5,2,180.00,360.00),(34,34,6,1,650.00,650.00),(35,35,3,1,250.00,250.00),(36,36,23,1,1299.00,1299.00),(37,37,23,1,1299.00,1299.00);
/*!40000 ALTER TABLE `detalle_pedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `documentos`
--

DROP TABLE IF EXISTS `documentos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `documentos` (
  `id_documento` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `tipo_documento` enum('DNI','RUC') NOT NULL,
  `numero_documento` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_documento`),
  UNIQUE KEY `numero_documento` (`numero_documento`),
  KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `documentos_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `documentos`
--

LOCK TABLES `documentos` WRITE;
/*!40000 ALTER TABLE `documentos` DISABLE KEYS */;
INSERT INTO `documentos` VALUES (2,11,'RUC','78547896'),(4,13,'DNI','75689526'),(5,13,'DNI','71854406'),(6,9,'DNI','15485965'),(7,14,'RUC','20100128056'),(8,12,'RUC','154789658'),(10,13,'DNI','75689521'),(11,16,'DNI','98574586'),(13,17,'RUC','20100070970');
/*!40000 ALTER TABLE `documentos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pago`
--

DROP TABLE IF EXISTS `pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pago` (
  `id_pago` int NOT NULL AUTO_INCREMENT,
  `id_pedido` int NOT NULL,
  `fecha_pago` datetime DEFAULT CURRENT_TIMESTAMP,
  `monto` decimal(10,2) NOT NULL,
  `estado` varchar(50) NOT NULL,
  `metodo_pago` varchar(50) NOT NULL,
  `token_transaccion` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_pago`),
  KEY `id_pedido` (`id_pedido`),
  CONSTRAINT `pago_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedido` (`id_pedido`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pago`
--

LOCK TABLES `pago` WRITE;
/*!40000 ALTER TABLE `pago` DISABLE KEYS */;
INSERT INTO `pago` VALUES (1,29,'2026-06-24 19:10:19',5310.00,'APROBADO','TARJETA','SIM-54A66D0B'),(2,30,'2026-06-25 19:25:41',2242.00,'APROBADO','YAPE','SIM-54875D74'),(3,31,'2026-06-25 19:32:15',448.40,'APROBADO','YAPE','SIM-B3FA1EB7'),(4,32,'2026-06-26 15:23:58',88.50,'APROBADO','YAPE','SIM-2FCE274D'),(5,33,'2026-06-27 21:07:35',424.80,'APROBADO','YAPE','SIM-4BFBAC47'),(6,34,'2026-06-27 21:18:37',767.00,'APROBADO','TARJETA','SIM-BF27EB30'),(7,35,'2026-06-28 14:51:41',295.00,'APROBADO','YAPE','SIM-54721E9F'),(8,36,'2026-06-28 22:16:26',1532.82,'APROBADO','TARJETA','SIM-4ED10BC1'),(9,37,'2026-06-28 22:29:25',1532.82,'APROBADO','YAPE','SIM-5A775A01');
/*!40000 ALTER TABLE `pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedido`
--

DROP TABLE IF EXISTS `pedido`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedido` (
  `id_pedido` int NOT NULL AUTO_INCREMENT,
  `id_comprador` int NOT NULL,
  `fecha_pedido` datetime DEFAULT CURRENT_TIMESTAMP,
  `total` decimal(10,2) NOT NULL,
  `estado` varchar(50) NOT NULL,
  `igv` decimal(10,2) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_pedido`),
  KEY `id_comprador` (`id_comprador`),
  CONSTRAINT `pedido_ibfk_1` FOREIGN KEY (`id_comprador`) REFERENCES `comprador` (`id_comprador`)
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedido`
--

LOCK TABLES `pedido` WRITE;
/*!40000 ALTER TABLE `pedido` DISABLE KEYS */;
INSERT INTO `pedido` VALUES (1,9,'2026-06-24 17:01:50',247.80,'PENDIENTE_PAGO',37.80,210.00),(2,9,'2026-06-24 17:02:11',495.60,'PENDIENTE_PAGO',75.60,420.00),(3,9,'2026-06-24 17:03:27',495.60,'PENDIENTE_PAGO',75.60,420.00),(4,9,'2026-06-24 17:06:46',11.80,'PENDIENTE_PAGO',1.80,10.00),(5,9,'2026-06-24 17:08:39',11.80,'PENDIENTE_PAGO',1.80,10.00),(6,5,'2026-06-24 17:18:35',11.80,'PENDIENTE_PAGO',1.80,10.00),(7,5,'2026-06-24 17:20:27',11.80,'PENDIENTE_PAGO',1.80,10.00),(8,5,'2026-06-24 17:24:15',11.80,'PENDIENTE_PAGO',1.80,10.00),(9,5,'2026-06-24 17:28:52',2950.00,'PENDIENTE_PAGO',450.00,2500.00),(10,5,'2026-06-24 17:33:59',2950.00,'PENDIENTE_PAGO',450.00,2500.00),(11,8,'2026-06-24 17:34:50',247.80,'PENDIENTE_PAGO',37.80,210.00),(12,5,'2026-06-24 17:38:29',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(13,5,'2026-06-24 17:39:08',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(14,5,'2026-06-24 17:51:35',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(15,5,'2026-06-24 17:52:07',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(16,5,'2026-06-24 18:07:38',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(17,5,'2026-06-24 18:08:22',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(18,5,'2026-06-24 18:09:13',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(19,5,'2026-06-24 18:18:35',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(20,5,'2026-06-24 18:22:26',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(21,5,'2026-06-24 18:22:31',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(22,5,'2026-06-24 18:22:41',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(23,5,'2026-06-24 18:23:55',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(24,5,'2026-06-24 18:24:05',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(25,5,'2026-06-24 18:26:26',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(26,5,'2026-06-24 18:26:57',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(27,5,'2026-06-24 18:29:23',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(28,5,'2026-06-24 18:29:30',5310.00,'PENDIENTE_PAGO',810.00,4500.00),(29,5,'2026-06-24 19:09:38',5310.00,'PAGADO',810.00,4500.00),(30,5,'2026-06-25 19:25:25',2242.00,'PAGADO',342.00,1900.00),(31,5,'2026-06-25 19:32:07',448.40,'PAGADO',68.40,380.00),(32,5,'2026-06-26 15:23:46',88.50,'PAGADO',13.50,75.00),(33,10,'2026-06-27 21:07:28',424.80,'PAGADO',64.80,360.00),(34,10,'2026-06-27 21:18:14',767.00,'PAGADO',117.00,650.00),(35,8,'2026-06-28 14:51:29',295.00,'PAGADO',45.00,250.00),(36,12,'2026-06-28 22:16:12',1532.82,'PAGADO',233.82,1299.00),(37,13,'2026-06-28 22:29:10',1532.82,'PAGADO',233.82,1299.00);
/*!40000 ALTER TABLE `pedido` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `id_producto` int NOT NULL AUTO_INCREMENT,
  `id_vendedor` int NOT NULL,
  `id_categoria` int NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `descripcion` text,
  `precio` decimal(10,2) NOT NULL,
  `stock` int NOT NULL,
  `estado` varchar(255) NOT NULL,
  PRIMARY KEY (`id_producto`),
  KEY `id_vendedor` (`id_vendedor`),
  KEY `id_categoria` (`id_categoria`),
  CONSTRAINT `producto_ibfk_1` FOREIGN KEY (`id_vendedor`) REFERENCES `vendedor` (`id_vendedor`),
  CONSTRAINT `producto_ibfk_2` FOREIGN KEY (`id_categoria`) REFERENCES `categoria` (`id_categoria`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES (1,2,1,'Laptop Gamer Intel i7 16GB RAM','Laptop de alta gama ideal para videojuegos y arquitectura grÃ¡fica.',4500.00,10,'NO_DISPONIBLE'),(2,2,1,'Smartphone 128GB CÃ¡mara Pro','TelÃ©fono inteligente con triple cÃ¡mara trasera y pantalla AMOLED.',2300.00,15,'NO_DISPONIBLE'),(3,2,1,'Teclado MecÃ¡nico RGB Switch Blue','Teclado retroiluminado con switches mecÃ¡nicos para alta velocidad de escritura.',250.00,29,'NO_DISPONIBLE'),(4,2,1,'Monitor Curvo 24\" FHD 165Hz','Monitor curvo ideal para gaming con mÃ­nima latencia y alta tasa de refresco.',850.00,8,'NO_DISPONIBLE'),(5,2,1,'Mouse Gamer Ã“ptico 16000 DPI','Mouse ergonÃ³mico con botones programables y sensor Ã³ptico avanzado.',180.00,23,'NO_DISPONIBLE'),(6,2,1,'AudÃ­fonos InalÃ¡mbricos Noise Cancelling','Auriculares circumaurales con cancelaciÃ³n activa de ruido y baterÃ­a de 30h.',650.00,11,'NO_DISPONIBLE'),(7,2,1,'Impresora Multifuncional InyecciÃ³n','Impresora a color con sistema continuo de tinta original y conectividad Wi-Fi.',720.00,5,'NO_DISPONIBLE'),(8,2,1,'Disco Duro SÃ³lido SSD NVMe 1TB','Unidad de estado sÃ³lido ultra rÃ¡pida M.2 con velocidades de lectura de hasta 3500MB/s.',380.00,34,'NO_DISPONIBLE'),(9,2,1,'Memoria RAM DDR4 16GB 3200MHz','MÃ³dulo de memoria RAM con disipador tÃ©rmico para optimizaciÃ³n del sistema.',210.00,50,'NO_DISPONIBLE'),(10,2,1,'Tarjeta de Video RTX 4060 8GB','Tarjeta grÃ¡fica de nueva generaciÃ³n con soporte para Ray Tracing y DLSS.',1650.00,6,'NO_DISPONIBLE'),(11,4,2,'Estrella','Estrella',80.00,150,'NO_DISPONIBLE'),(12,3,2,'admin','dada',10.00,2,'NO_DISPONIBLE'),(13,5,2,'Regadera','Para regar plantas',20.00,10,'NO_DISPONIBLE'),(14,5,3,'Polo rojo','Polo rojo ',20.00,10,'DISPONIBLE'),(15,5,4,'Olla ','Olla',30.00,50,'DISPONIBLE'),(16,3,1,'Testing','testing',15.00,95,'NO_DISPONIBLE'),(17,5,7,'Bicicleta Spinning Estacionaria Volante 8 Kg Cardio Fitness Negro Y Roja','Soporta hasta 122 kg.',500.00,20,'DISPONIBLE'),(18,5,7,'Mancuernas De Caucho Ajustable Proiron 20kg','-Peso: 20 kg\r\n-Con recubrimiento.\r\n-Hecha en: caucho y acero.\r\n-Con identificador de peso.\r\n-Forma del producto redonda.',229.00,30,'DISPONIBLE'),(19,5,7,'Guantes De Boxeo Rdx F15 Color Negro Talla 16oz','-La fabricaciÃ³n en cuero ConvEX Skin Combat y el molde Quadro-Dome dispersan la fuerza del impacto en toda la superficie.\r\n\r\n-El acolchado de espuma EVA y XFOAM en la palma absorbe el impacto de los golpes pesados contra la bolsa de entrenamiento.',258.00,10,'DISPONIBLE'),(20,5,6,'Cama Antiestres Perro Colchon Ortopedica 90x63cm Grande Gris DiseÃ±o Cama Antiestres Con Soporte Ortopedico','-TamaÃ±o: Grande 90CM.\r\n-Es a prueba de agua.\r\n-Es lavable.\r\n-Dimensiones: 63cm de ancho, 16cm de altura y 90cm de largo.',129.00,15,'DISPONIBLE'),(21,5,6,'Rasuradora Profesional Recargable Para Mascotas Kemei Km1991 Negro','-Material de la hoja: Acero inoxidable.\r\n-NÃºmero de velocidades: 1',90.00,50,'DISPONIBLE'),(22,8,8,'Silla De Oficina Evox Ct256-sb Con Soporte Lumbar Negro Material del tapizado Textil','Peso mÃ¡ximo soportado: 95 kg. Soporte lumbar regulable. Tiene apoya cabeza.',296.00,20,'DISPONIBLE'),(23,8,8,'Impresora Mf Brother Mfct930dw Wifi Usb Duplex Color Negro','Voltaje: 220V. ResoluciÃ³n de impresiÃ³n de hasta 6000 x 1200 ppp para resultados nÃ­tidos y detallados. Velocidad de impresiÃ³n de hasta 30 ppm en negro y 26 ppm en color en modo Eco. Conectividad inalÃ¡mbrica de dos bandas (2.4 GHz/5 GHz) y USB 2.0 de alta velocidad.\r\n',1299.00,18,'DISPONIBLE');
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto_imagen`
--

DROP TABLE IF EXISTS `producto_imagen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto_imagen` (
  `id_imagen` int NOT NULL AUTO_INCREMENT,
  `id_producto` int NOT NULL,
  `url_imagen` varchar(255) NOT NULL,
  PRIMARY KEY (`id_imagen`),
  KEY `id_producto` (`id_producto`),
  CONSTRAINT `producto_imagen_ibfk_1` FOREIGN KEY (`id_producto`) REFERENCES `producto` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto_imagen`
--

LOCK TABLES `producto_imagen` WRITE;
/*!40000 ALTER TABLE `producto_imagen` DISABLE KEYS */;
INSERT INTO `producto_imagen` VALUES (1,1,'https://res.cloudinary.com/dindulij3/image/upload/v1782182042/cld-sample-4.jpg'),(2,2,'https://res.cloudinary.com/dindulij3/image/upload/v1782182041/cld-sample-3.jpg'),(3,3,'https://res.cloudinary.com/dindulij3/image/upload/v1782182042/cld-sample-5.jpg'),(4,4,'https://res.cloudinary.com/dindulij3/image/upload/v1782182041/cld-sample-2.jpg'),(5,5,'https://res.cloudinary.com/dindulij3/image/upload/v1782182030/samples/landscapes/architecture-signs.jpg'),(6,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782182041/cld-sample.jpg'),(7,7,'https://res.cloudinary.com/dindulij3/image/upload/v1782182029/samples/sheep.jpg'),(8,8,'https://res.cloudinary.com/dindulij3/image/upload/v1782182041/cld-sample-3.jpg'),(9,9,'https://res.cloudinary.com/dindulij3/image/upload/v1782182036/samples/smile.jpg'),(10,10,'https://res.cloudinary.com/dindulij3/image/upload/v1782182042/cld-sample-4.jpg'),(11,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245969/focd02gzy64uvfg7anpy.png'),(12,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245970/czxko8zmpg732xhmnj7o.png'),(13,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245972/uwmkskbrxowkhsxkusxk.png'),(14,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245973/weeyymmmi2edtnkx7ddh.png'),(15,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245974/zpabl9x3rhtgzmil0pbd.png'),(16,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245974/ljdc3dw6akp5hu2njcet.png'),(17,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245975/hz6nzymw1clm7rsfptro.png'),(18,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245976/uboshpdvt3hfyx0mt1pa.png'),(19,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245978/dxrojgfpecazhyrfzqlh.png'),(20,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782245979/scs4zbawqo2ycgif46fn.png'),(21,12,'https://res.cloudinary.com/dindulij3/image/upload/v1782268197/dnvmvpptz5erosdqyxib.png'),(22,12,'https://res.cloudinary.com/dindulij3/image/upload/v1782268198/pgdz2tw2znokssjzxxge.png'),(23,13,'https://res.cloudinary.com/dindulij3/image/upload/v1782317002/i7v8b8nnozpmfiyen4oy.png'),(24,14,'https://res.cloudinary.com/dindulij3/image/upload/v1782416429/bbb12jngrctpncmer83t.jpg'),(25,15,'https://res.cloudinary.com/dindulij3/image/upload/v1782420076/zy3u6tkvq14nntlmisb6.jpg'),(26,16,'https://res.cloudinary.com/dindulij3/image/upload/v1782505391/ujsdvgkvqbmhrzv0xaf5.png'),(27,17,'https://res.cloudinary.com/dindulij3/image/upload/v1782692001/rjz8zpc6ukpcwwbt1blt.webp'),(28,18,'https://res.cloudinary.com/dindulij3/image/upload/v1782692482/dd9kexielqnv8yjjtqve.png'),(29,18,'https://res.cloudinary.com/dindulij3/image/upload/v1782692483/tzm45awwxfefzkbjdbcv.png'),(30,19,'https://res.cloudinary.com/dindulij3/image/upload/v1782692681/p8h8gw7tjk6ygakm49bb.png'),(31,19,'https://res.cloudinary.com/dindulij3/image/upload/v1782692683/dbkc3wkh9gsgm04texxi.png'),(32,20,'https://res.cloudinary.com/dindulij3/image/upload/v1782692885/phtemf0zugnhb8n13wnd.png'),(33,20,'https://res.cloudinary.com/dindulij3/image/upload/v1782692887/xvq4yb2dzaqbh4cdlnm5.png'),(34,21,'https://res.cloudinary.com/dindulij3/image/upload/v1782693497/ejmjxaiykpytdhzhzmtu.png'),(35,21,'https://res.cloudinary.com/dindulij3/image/upload/v1782693498/geyhmi2t1cljblq6zfml.png'),(36,21,'https://res.cloudinary.com/dindulij3/image/upload/v1782693500/i8l0apsqjosodmic9hgj.png'),(37,22,'https://res.cloudinary.com/dindulij3/image/upload/v1782693965/gnbjejjv4zvf1idjydxd.png'),(38,23,'https://res.cloudinary.com/dindulij3/image/upload/v1782695569/k2iwitccqnw2axkwdjrz.png');
/*!40000 ALTER TABLE `producto_imagen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `solicitud_producto`
--

DROP TABLE IF EXISTS `solicitud_producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `solicitud_producto` (
  `id_solicitud` int NOT NULL AUTO_INCREMENT,
  `id_vendedor` int NOT NULL,
  `id_categoria` int NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `descripcion` text,
  `precio` decimal(10,2) NOT NULL,
  `stock` int NOT NULL,
  `fecha_solicitud` datetime DEFAULT CURRENT_TIMESTAMP,
  `estado` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id_solicitud`),
  KEY `id_categoria` (`id_categoria`),
  KEY `fk_solicitud_vendedor` (`id_vendedor`),
  CONSTRAINT `fk_solicitud_vendedor` FOREIGN KEY (`id_vendedor`) REFERENCES `vendedor` (`id_vendedor`) ON DELETE CASCADE,
  CONSTRAINT `solicitud_producto_ibfk_2` FOREIGN KEY (`id_categoria`) REFERENCES `categoria` (`id_categoria`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `solicitud_producto`
--

LOCK TABLES `solicitud_producto` WRITE;
/*!40000 ALTER TABLE `solicitud_producto` DISABLE KEYS */;
INSERT INTO `solicitud_producto` VALUES (6,4,2,'Estrella','Estrella',80.00,150,'2026-06-23 20:19:42','APROBADO'),(7,5,2,'Matamoscas','Para matar moscas',5.00,70,'2026-06-23 21:06:21','RECHAZADO'),(8,3,2,'admin','dada',10.00,2,'2026-06-24 02:30:01','APROBADO'),(9,3,2,'Cifrut 2L','Para los cabineros',10.00,500,'2026-06-24 05:02:17','RECHAZADO'),(10,5,2,'Regadera','Para regar plantas',20.00,10,'2026-06-24 16:03:23','APROBADO'),(11,5,3,'Polo rojo','Polo rojo ',20.00,10,'2026-06-25 19:40:30','APROBADO'),(12,5,4,'Olla ','Olla',30.00,50,'2026-06-25 20:41:16','APROBADO'),(13,3,1,'Testing','testing',15.00,100,'2026-06-26 20:23:14','APROBADO'),(14,5,7,'Bicicleta Spinning Estacionaria Volante 8 Kg Cardio Fitness Negro Y Roja','Soporta hasta 122 kg.',500.00,20,'2026-06-29 00:13:21','APROBADO'),(15,5,7,'Mancuernas De Caucho Ajustable Proiron 20kg','-Peso: 20 kg\r\n-Con recubrimiento.\r\n-Hecha en: caucho y acero.\r\n-Con identificador de peso.\r\n-Forma del producto redonda.',229.00,30,'2026-06-29 00:21:24','APROBADO'),(16,5,7,'Guantes De Boxeo Rdx F15 Color Negro Talla 16oz','-La fabricaciÃ³n en cuero ConvEX Skin Combat y el molde Quadro-Dome dispersan la fuerza del impacto en toda la superficie.\r\n\r\n-El acolchado de espuma EVA y XFOAM en la palma absorbe el impacto de los golpes pesados contra la bolsa de entrenamiento.',258.00,10,'2026-06-29 00:24:43','APROBADO'),(17,5,6,'Cama Antiestres Perro Colchon Ortopedica 90x63cm Grande Gris DiseÃ±o Cama Antiestres Con Soporte Ortopedico','-TamaÃ±o: Grande 90CM.\r\n-Es a prueba de agua.\r\n-Es lavable.\r\n-Dimensiones: 63cm de ancho, 16cm de altura y 90cm de largo.',129.00,15,'2026-06-29 00:28:07','APROBADO'),(18,5,6,'Rasuradora Profesional Recargable Para Mascotas Kemei Km1991 Negro','-Material de la hoja: Acero inoxidable.\r\n-NÃºmero de velocidades: 1',90.00,50,'2026-06-29 00:38:20','APROBADO'),(19,8,8,'Silla De Oficina Evox Ct256-sb Con Soporte Lumbar Negro Material del tapizado Textil','Peso mÃ¡ximo soportado: 95 kg. Soporte lumbar regulable. Tiene apoya cabeza.',296.00,20,'2026-06-29 00:46:06','APROBADO'),(20,8,8,'Impresora Mf Brother Mfct930dw Wifi Usb Duplex Color Negro','Voltaje: 220V. ResoluciÃ³n de impresiÃ³n de hasta 6000 x 1200 ppp para resultados nÃ­tidos y detallados. Velocidad de impresiÃ³n de hasta 30 ppm en negro y 26 ppm en color en modo Eco. Conectividad inalÃ¡mbrica de dos bandas (2.4 GHz/5 GHz) y USB 2.0 de alta velocidad.\r\n',1299.00,20,'2026-06-29 01:12:49','APROBADO');
/*!40000 ALTER TABLE `solicitud_producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `solicitud_producto_imagen`
--

DROP TABLE IF EXISTS `solicitud_producto_imagen`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `solicitud_producto_imagen` (
  `id_imagen_solicitud` int NOT NULL AUTO_INCREMENT,
  `id_solicitud` int NOT NULL,
  `url_imagen` varchar(255) NOT NULL,
  PRIMARY KEY (`id_imagen_solicitud`),
  KEY `fk_solicitud_imagen_producto` (`id_solicitud`),
  CONSTRAINT `fk_solicitud_imagen_producto` FOREIGN KEY (`id_solicitud`) REFERENCES `solicitud_producto` (`id_solicitud`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `solicitud_producto_imagen`
--

LOCK TABLES `solicitud_producto_imagen` WRITE;
/*!40000 ALTER TABLE `solicitud_producto_imagen` DISABLE KEYS */;
INSERT INTO `solicitud_producto_imagen` VALUES (11,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245969/focd02gzy64uvfg7anpy.png'),(12,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245970/czxko8zmpg732xhmnj7o.png'),(13,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245972/uwmkskbrxowkhsxkusxk.png'),(14,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245973/weeyymmmi2edtnkx7ddh.png'),(15,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245974/zpabl9x3rhtgzmil0pbd.png'),(16,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245974/ljdc3dw6akp5hu2njcet.png'),(17,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245975/hz6nzymw1clm7rsfptro.png'),(18,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245976/uboshpdvt3hfyx0mt1pa.png'),(19,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245978/dxrojgfpecazhyrfzqlh.png'),(20,6,'https://res.cloudinary.com/dindulij3/image/upload/v1782245979/scs4zbawqo2ycgif46fn.png'),(21,7,'https://res.cloudinary.com/dindulij3/image/upload/v1782248777/r86cxcxdjqlr8kylqsld.png'),(22,7,'https://res.cloudinary.com/dindulij3/image/upload/v1782248778/gsioai58ruiqbha5dht9.png'),(23,8,'https://res.cloudinary.com/dindulij3/image/upload/v1782268197/dnvmvpptz5erosdqyxib.png'),(24,8,'https://res.cloudinary.com/dindulij3/image/upload/v1782268198/pgdz2tw2znokssjzxxge.png'),(25,9,'https://res.cloudinary.com/dindulij3/image/upload/v1782277334/c26lowkel3qqb5fij9wl.png'),(26,10,'https://res.cloudinary.com/dindulij3/image/upload/v1782317002/i7v8b8nnozpmfiyen4oy.png'),(27,11,'https://res.cloudinary.com/dindulij3/image/upload/v1782416429/bbb12jngrctpncmer83t.jpg'),(28,12,'https://res.cloudinary.com/dindulij3/image/upload/v1782420076/zy3u6tkvq14nntlmisb6.jpg'),(29,13,'https://res.cloudinary.com/dindulij3/image/upload/v1782505391/ujsdvgkvqbmhrzv0xaf5.png'),(30,14,'https://res.cloudinary.com/dindulij3/image/upload/v1782692001/rjz8zpc6ukpcwwbt1blt.webp'),(31,15,'https://res.cloudinary.com/dindulij3/image/upload/v1782692482/dd9kexielqnv8yjjtqve.png'),(32,15,'https://res.cloudinary.com/dindulij3/image/upload/v1782692483/tzm45awwxfefzkbjdbcv.png'),(33,16,'https://res.cloudinary.com/dindulij3/image/upload/v1782692681/p8h8gw7tjk6ygakm49bb.png'),(34,16,'https://res.cloudinary.com/dindulij3/image/upload/v1782692683/dbkc3wkh9gsgm04texxi.png'),(35,17,'https://res.cloudinary.com/dindulij3/image/upload/v1782692885/phtemf0zugnhb8n13wnd.png'),(36,17,'https://res.cloudinary.com/dindulij3/image/upload/v1782692887/xvq4yb2dzaqbh4cdlnm5.png'),(37,18,'https://res.cloudinary.com/dindulij3/image/upload/v1782693497/ejmjxaiykpytdhzhzmtu.png'),(38,18,'https://res.cloudinary.com/dindulij3/image/upload/v1782693498/geyhmi2t1cljblq6zfml.png'),(39,18,'https://res.cloudinary.com/dindulij3/image/upload/v1782693500/i8l0apsqjosodmic9hgj.png'),(40,19,'https://res.cloudinary.com/dindulij3/image/upload/v1782693965/gnbjejjv4zvf1idjydxd.png'),(41,20,'https://res.cloudinary.com/dindulij3/image/upload/v1782695569/k2iwitccqnw2axkwdjrz.png');
/*!40000 ALTER TABLE `solicitud_producto_imagen` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token_recuperacion`
--

DROP TABLE IF EXISTS `token_recuperacion`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `token_recuperacion` (
  `id_token` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `token` varchar(255) DEFAULT NULL,
  `fecha_expiracion` datetime NOT NULL,
  `usado` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`id_token`),
  UNIQUE KEY `uk_token` (`token`),
  KEY `idx_token_usuario` (`id_usuario`),
  CONSTRAINT `token_rec_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token_recuperacion`
--

LOCK TABLES `token_recuperacion` WRITE;
/*!40000 ALTER TABLE `token_recuperacion` DISABLE KEYS */;
INSERT INTO `token_recuperacion` VALUES (1,16,'003a8440d79349c1997a31037236bc472c8d788a','2026-06-28 23:13:33',1),(2,17,'94276e4bd1f042beac232b6273ba8f9dd554f4cd','2026-06-28 23:27:57',1);
/*!40000 ALTER TABLE `token_recuperacion` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `primer_nombre` varchar(255) DEFAULT NULL,
  `segundo_nombre` varchar(255) DEFAULT NULL,
  `apellido_paterno` varchar(255) DEFAULT NULL,
  `apellido_materno` varchar(255) DEFAULT NULL,
  `correo` varchar(255) DEFAULT NULL,
  `contrasena` varchar(255) NOT NULL,
  `telefono` varchar(255) DEFAULT NULL,
  `fecha_registro` datetime DEFAULT CURRENT_TIMESTAMP,
  `departamento` varchar(255) DEFAULT NULL,
  `provincia` varchar(255) DEFAULT NULL,
  `distrito` varchar(255) DEFAULT NULL,
  `estado` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `correo` (`correo`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (2,'Daniel',NULL,'Guerrero',NULL,'dani.guerrero@tienda.com','$2a$10$wL/QWGoIB0ANnX4RZv8MiePTLtfLQNCv/ZBCS9kVhmMxCdyGWlBzu','987654321','2026-05-27 23:25:24',NULL,NULL,NULL,'ACTIVO'),(9,'Daniel','Daniel','Daniel','Daniel','Daniel','$2a$10$4CdFZGt.Ixfd/.VrCTUwh.gNn5gw84U7nC37B64WpxlKzYCen74Xa','Daniel','2026-06-11 01:09:23','Lambayeque','FerreÃ±afe','CaÃ±aris','ACTIVO'),(10,'Elias','Elias','Elias','Elias','Elias@gmail.cm','$2a$10$YIZ0UsBChep/0MrohQNpn.ZkfIUes2nkD9w/1dujZgMdbNPxzBI8y','984623456','2026-06-18 15:59:31',NULL,NULL,NULL,'ACTIVO'),(11,'Elias','Elias','Elias','Elias','Elias@gmail.com','$2a$10$WfvGKfVUZoJDxQnnmlNY4e4c1rcpAHRuQMd7imKdm8zuW042Y3s7.','156365254',NULL,'Comas','Comas','Comas','ACTIVO'),(12,'Makanaki','Makanaki','Makanaki','Makanaki','Makanaki@gmail.com','$2a$10$3e0PHLx.vPOHnXYjtRD5aups5fXGJ4xRlNPTTwXD0rbUxIe2ZB9Zq','154652365',NULL,'Junin','Tarma','La Union','ACTIVO'),(13,'Adam','','Solovyov','Quispe','Solovyov981@gmail.com','$2a$10$c/1lduIQNtGjjPqcZzOxc.e2Bm2DNT0LKVDtpb.snmuVjAH.BU7/m','985645785',NULL,'Lima','Lima','Lima','ACTIVO'),(14,'Albertito','Yaco','Perez','Chavez','sotido5607@divahd.com','$2a$10$sxmPdgFS87.mIosWEXpl1.ATKRb/rCFsVUkKmCSdv9ilJ6RrQY7L6','956857458','2026-06-27 21:06:41','Lima','Lima','Comas',NULL),(15,'Carlos','Carlos','Carlos','Carlos','Carlos','$2a$10$ymIFivtREvp6s9jPBn4uwu1L71MwAuwRk7fQUMv3xEOdp88P7uNWG','755222999','2026-06-28 18:56:20',NULL,NULL,NULL,NULL),(16,'gaea','gaea','gaea','gaea','xojeg27645@disiok.com','$2a$10$e8sq/ra4NdL3IQDgyg98UOK4dTP5LpSYEcALetT/Qrfe0vZox/5My','956854754','2026-06-28 22:12:29','Loreto','Loreto','Parinari','ACTIVO'),(17,'zzzzzzz','zzzzzzz','zzzzzzz','zzzzzzz','doyexam742@disiok.com','$2a$10$GsXW8sAOhkrCTydBfdpAxebri8DmajTjmX9WlgGVps8L1MmOsYi.a','968574521','2026-06-28 22:27:41','Lima','Lima','Lima','ACTIVO');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `vendedor`
--

DROP TABLE IF EXISTS `vendedor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vendedor` (
  `id_vendedor` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `nombre_tienda` varchar(120) NOT NULL,
  `reputacion` decimal(3,2) DEFAULT '0.00',
  PRIMARY KEY (`id_vendedor`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  UNIQUE KEY `nombre_tienda` (`nombre_tienda`),
  CONSTRAINT `vendedor_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vendedor`
--

LOCK TABLES `vendedor` WRITE;
/*!40000 ALTER TABLE `vendedor` DISABLE KEYS */;
INSERT INTO `vendedor` VALUES (2,2,'TecnologÃ­a gdani4l',0.00),(3,9,'Tienda de Daniel',0.00),(4,11,'Tienda de Elias',0.00),(5,12,'Tienda de Makanaki',0.00),(7,14,'Tienda de Albertito',5.00),(8,13,'Tienda de Adam',5.00),(9,16,'Tienda de gaea',5.00),(10,17,'Tienda de zzzzzzz',5.00);
/*!40000 ALTER TABLE `vendedor` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-29  3:38:52
