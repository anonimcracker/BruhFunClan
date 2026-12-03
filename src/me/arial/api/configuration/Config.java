package me.arial.api.configuration;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import me.arial.api.misc.ColorParser;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;

public abstract class Config {
   private File rawConfig;
   protected YamlConfiguration config;
   private static String[] _c_e265c2;
   private static byte[][] _b_4fec86;

   public Config(Plugin var1, String var2, boolean var3) {
      this.rawConfig = new File(
         var1.getDataFolder(), var2 + new String(new char[]{(char)('\uec5a' ^ '\uec74'), (char)('쁼' ^ '쀅'), (char)(24832 ^ 24941), (char)(28320 ^ 28364)})
      );
      boolean var4 = false;
      if (!this.rawConfig.exists()) {
         try {
            this.rawConfig.createNewFile();
            var4 = true;
         } catch (IOException var7) {
            throw new RuntimeException(var7);
         }
      }

      this.config = this.loadConfiguration(this.rawConfig, var3);
      if (var4) {
         this.onFirstLoad();
      }

      this.checkDefault();
      this.save();
   }

   public Config(Plugin var1, String var2) {
      this(var1, var2, true);
   }

   protected void save() {
      this._native_api_15();
   }

   protected void setIfNotExists(String var1, Object var2) {
      this._native_api_16(var1, var2);
   }

   protected abstract void onFirstLoad();

   protected abstract void checkDefault();

   public void reload() {
      this._native_api_17();
   }

   public final File sourceFile() {
      return this._native_api_18();
   }

   public boolean reload(byte[] var1) {
      return this._native_api_19(var1);
   }

   private YamlConfiguration newConfiguration(boolean var1) {
      return this._native_api_20(var1);
   }

   private YamlConfiguration loadConfiguration(@NotNull File var1, boolean var2) {
      return this._native_api_21(var1, var2);
   }

   private static void _sec_c7f95() {
   }

   static {
      _native_clinit_22();
   }

   private static String _str_c13c7a(int var0, int var1) {
      String var2 = _c_e265c2[var0];
      switch (var2 != null ? 738577200 : -1393743235) {
         case -1393743235:
            byte[] var3 = _b_4fec86[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               51, -87, 97, -9, 26, -7, -69, 22, -96, 79, 54, 60, -58, -89, 3, 113, 42, 31, -47, -116, 57, -81, 87, -39, 27, 34, -60, 30, -53, 60, -126, 59
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 122435701 : 274967387) {
                  case 122435701:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (322318883) {
                        case 322318883:
                           continue;
                        default:
                           throw null;
                     }
                  case 274967387:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e265c2[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 738577200:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_4fec86[0] = new byte[]{-7, -36, -46, -50, -4, -103, 70, 45, 70, 58, -113, 75};
      _b_4fec86[1] = new byte[]{-61, 107, -19, 91, -87, 46, 60, -74, 31, -42, -73, -111, 108, 116};
      _b_4fec86[2] = new byte[]{-104, -118, -89, -11, -87, -34, 41, 20, 11, 121, -31, 48, 113, -116, -59, 99, -49, 59, 2, -114, -112, -104, -105, -41};
      _b_4fec86[3] = new byte[]{46, -122, 104, 15, 68, -60, -92, -20, -32};
      _b_4fec86[4] = new byte[]{58, 112, 4, -67, 92, 45, -35};
      _b_4fec86[5] = new byte[]{115, 96, -56, -42, 78};
      _b_4fec86[6] = new byte[]{43, 2, -123, 125, 2, 83};
   }

   private void _native_api_15() {
      if ((4980 * 4981 & 1) != 0) {
         throw null;
      } else {
         try {
            this.config.save(this.rawConfig);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      }
   }

   private void _native_api_16(String var1, Object var2) {
      switch ((845 * 846 & 1) != 0 ? -8385834 : -305357865) {
         case -305357865:
            switch (!this.config.contains(var1) ? 545358434 : 187141213) {
               case 545358434:
                  this.config.set(var1, var2);
               case 187141213:
                  return;
               default:
                  throw null;
            }
         case -8385834:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17() {
      switch ((4478 * 4479 & 1) != 0 ? 246793181 : 296682756) {
         case 246793181:
            throw null;
         case 296682756:
            this.config = _jvm_bridge_23(this, this.rawConfig, (((148509855 ^ -148509854) + ((148509855 & -148509854) << 1)) != 0));
            return;
         default:
            throw null;
      }
   }

   private File _native_api_18() {
      switch ((9024 * 9025 & 1) != 0 ? 1016009472 : 425338865) {
         case 425338865:
            return this.rawConfig;
         case 1016009472:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_19(byte[] var1) {
      if ((2763 * 2764 & 1) != 0) {
         throw null;
      } else {
         YamlConfiguration var2 = _jvm_bridge_24(this, ((262648187 ^ 262648186) != 0));

         try {
            var2.loadFromString(new String(var1, StandardCharsets.UTF_8));
         } catch (InvalidConfigurationException var5) {
            Logger var10000 = Bukkit.getLogger();
            Level var10001 = Level.SEVERE;
            String var4 = String.valueOf(this.rawConfig);
            var10000.log(
               var10001,
               new String(
                     new char[]{
                        (char)('陎' ^ '阍'),
                        (char)(27579 ^ 27610),
                        (char)(29567 ^ 29457),
                        (char)(19582 ^ 19472),
                        (char)('꼊' ^ '꽥'),
                        (char)('蛂' ^ '蚶'),
                        (char)('裲' ^ '裒'),
                        (char)(4208 ^ 4124),
                        (char)('꧄' ^ 'ꦫ'),
                        (char)('\udfca' ^ '\udfab'),
                        (char)(17053 ^ 17145),
                        (char)('跽' ^ '距')
                     }
                  )
                  + var4,
               (Throwable)var5
            );
            return ((-935917671 ^ -935917671) != 0);
         }

         this.config = var2;
         return (((103075695 ^ -103075694) + ((103075695 & -103075694) << 1)) != 0);
      }
   }

   private YamlConfiguration _native_api_20(final boolean var1) {
      switch ((1093 * 1094 & 1) != 0 ? 1714080478 : -1140392423) {
         case -1140392423:
            return new BoostedConfiguration() {
               private static String[] _c_1d1ce9;
               private static byte[][] _b_d673a1;

               @Nullable
               public String getString(@NotNull String var1x, @Nullable String var2) {
                  return this._native_api_10(var1x, var2);
               }

               @NotNull
               public List<String> getStringList(@NotNull String var1x) {
                  return this._native_api_11(var1x);
               }

               private static Function _lambda_bridge_3() {
                  return _jvm_bridge_12();
               }

               private static void _sec_292682() {
               }

               static {
                  _native_clinit_13();
               }

               private static String _str_266ad7(int var0, int var1x) {
                  String var2 = _c_1d1ce9[var0];
                  switch (var2 != null ? -1954275515 : -1029377522) {
                     case -1954275515:
                        return var2;
                     case -1029377522:
                        byte[] var3 = _b_d673a1[var0];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           -1,
                           51,
                           -79,
                           -17,
                           64,
                           103,
                           104,
                           119,
                           -59,
                           -83,
                           -92,
                           112,
                           123,
                           17,
                           62,
                           -97,
                           -124,
                           -13,
                           84,
                           89,
                           -74,
                           2,
                           47,
                           -119,
                           -79,
                           -100,
                           31,
                           111,
                           105,
                           35,
                           -64,
                           34
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 268216397 : -270657936) {
                              case -270657936:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_1d1ce9[var0] = var7;
                                 return var7;
                              case 268216397:
                                 var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (1908258613) {
                                    case 1908258613:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_d673a1[0] = new byte[]{21, 114, -59, -67, -23, 51, 23, 41, 96, -73, -35, 35, -53, 65};
                  _b_d673a1[1] = new byte[]{115, 29, -29, 47, -44, 77, 110, -73, 73, -106, -25, -66, -21, 55, 108, 79, 70, -38, 19, -103, 56, 56, 123, 69};
                  _b_d673a1[2] = new byte[]{-90, -120, -65, -111, 90, -50, 112, 11, -63};
                  _b_d673a1[3] = new byte[]{-41, -61, 96, 103, 39, -102, -70};
                  _b_d673a1[4] = new byte[]{-4, -3, 29, -63, 87};
                  _b_d673a1[5] = new byte[]{-34, 42, -51, -89, 97, 127};
               }

               private String _native_api_10(String var1x, String var2) {
                  switch ((5011 * 5012 & 1) != 0 ? 534626996 : -1909693943) {
                     case -1909693943:
                        return switch (var1 ? 1620584076 : 2095377616) {
                           case 1620584076 -> {
                              yield _jvm_bridge_14(super.getString(var1x, var2));
                              switch (859382691) {
                                 case 859382691:
                                 default:
                                    throw null;
                              }
                           }
                           case 2095377616 -> super.getString(var1x, var2);
                           default -> throw null;
                        };
                     case 534626996:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private List<String> _native_api_11(String var1x) {
                  switch ((2148 * 2149 & 1) != 0 ? -635655441 : -1904441623) {
                     case -1904441623:
                        return switch (var1 ? -1490588648 : 1038580897) {
                           case -1490588648 -> {
                              yield super.getStringList(var1x).stream().map(_jvm_bridge_15()).collect(Collectors.toList());
                              switch (-1466594837) {
                                 case -1466594837:
                                 default:
                                    throw null;
                              }
                           }
                           case 1038580897 -> super.getStringList(var1x);
                           default -> throw null;
                        };
                     case -635655441:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static Function _jvm_bridge_12() {
                  return ColorParser::parse;
               }

               private static void _native_clinit_13() {
                  _c_1d1ce9 = new String[6];
                  _b_d673a1 = new byte[6][];
                  _str_chunk_0();
                  _sec_292682();
               }

               private static String _jvm_bridge_14(String var0) {
                  return ColorParser.parse(var0);
               }

               private static Function _jvm_bridge_15() {
                  return _lambda_bridge_3();
               }
            };
         case 1714080478:
            throw null;
         default:
            throw null;
      }
   }

   private YamlConfiguration _native_api_21(File var1, boolean var2) {
      if ((7656 * 7657 & 1) != 0) {
         throw null;
      } else {
         _jvm_bridge_25(
            var1,
            new String(
               new char[]{
                  (char)(19945 ^ 19887),
                  (char)('軙' ^ '躰'),
                  (char)(27173 ^ 27209),
                  (char)(25747 ^ 25846),
                  (char)(18976 ^ 18944),
                  (char)('넓' ^ '녰'),
                  (char)(19273 ^ 19240),
                  (char)('ꓗ' ^ '꒹'),
                  (char)('쩘' ^ '쨶'),
                  (char)('뮥' ^ '믊'),
                  (char)('\ue1a7' ^ '\ue1d3'),
                  (char)(10591 ^ 10623),
                  (char)(28552 ^ 28650),
                  (char)(11320 ^ 11357),
                  (char)('걪' ^ '걊'),
                  (char)(31762 ^ 31868),
                  (char)('ꐁ' ^ 'ꑴ'),
                  (char)(13421 ^ 13313),
                  (char)('\ue7b5' ^ '\ue7d9')
               }
            )
         );
         YamlConfiguration var3 = _jvm_bridge_26(this, var2);

         try {
            var3.load(var1);
         } catch (FileNotFoundException var6) {
         } catch (IOException var7) {
            Logger var10 = Bukkit.getLogger();
            Level var11 = Level.SEVERE;
            String var9 = String.valueOf(var1);
            var10.log(
               var11,
               new String(
                     new char[]{
                        (char)('ퟷ' ^ 'ힴ'),
                        (char)('\udcf0' ^ '\udc91'),
                        (char)('训' ^ '诃'),
                        (char)('뺟' ^ '뻱'),
                        (char)(21900 ^ 21987),
                        (char)('뛝' ^ '뚩'),
                        (char)(31025 ^ 30993),
                        (char)(4645 ^ 4681),
                        (char)(13261 ^ 13218),
                        (char)(8459 ^ 8554),
                        (char)('꒚' ^ '꓾'),
                        (char)('Ꚙ' ^ 'ꚸ')
                     }
                  )
                  + var9,
               (Throwable)var7
            );
         } catch (InvalidConfigurationException var8) {
            Logger var10000 = Bukkit.getLogger();
            Level var10001 = Level.SEVERE;
            String var5 = String.valueOf(var1);
            var10000.log(var10001, _str_c13c7a(0, 1474106505) + var5, (Throwable)var8);
         }

         return var3;
      }
   }

   private static void _native_clinit_22() {
      _c_e265c2 = new String[7];
      _b_4fec86 = new byte[7][];
      _str_chunk_0();
      _sec_c7f95();
   }

   private static YamlConfiguration _jvm_bridge_23(Config var0, File var1, boolean var2) {
      return var0.loadConfiguration(var1, var2);
   }

   private static YamlConfiguration _jvm_bridge_24(Config var0, boolean var1) {
      return var0.newConfiguration(var1);
   }

   private static void _jvm_bridge_25(Object var0, String var1) {
      Validate.notNull(var0, var1);
   }

   private static YamlConfiguration _jvm_bridge_26(Config var0, boolean var1) {
      return var0.newConfiguration(var1);
   }
}
