/*
 * package com.nirmal.project1.sessionManager;
 * 
 * import java.util.UUID; import redis.clients.jedis.Jedis; import
 * com.nirmal.project1.util.RedisManager;
 * 
 * public class SessionManager { private static final int EXPIRY_SECONDS = 3600;
 * // 1 hour
 * 
 * public static String createSession(Long userId) { String sessionId =
 * UUID.randomUUID().toString(); try (Jedis jedis =
 * RedisManager.getConnection()) { jedis.setex("session:" + sessionId,
 * EXPIRY_SECONDS, String.valueOf(userId)); } return sessionId; }
 * 
 * public static String getUserIdFromSession(String sessionId) { try (Jedis
 * jedis = RedisManager.getConnection()) { return jedis.get("session:" +
 * sessionId); } }
 * 
 * public static void deleteSession(String sessionId) { try (Jedis jedis =
 * RedisManager.getConnection()) { jedis.del("session:" + sessionId); } } }
 */