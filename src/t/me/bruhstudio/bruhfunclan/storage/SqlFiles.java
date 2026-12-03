package t.me.bruhstudio.bruhfunclan.storage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

public final class SqlFiles {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private static String[] _c_5870b8;
   private static byte[][] _b_9d4252;

   private SqlFiles() {
   }

   public static boolean exists(File var0) {
      return _native_api_34(var0);
   }

   public static boolean isFile(File var0) {
      return _native_api_35(var0);
   }

   public static boolean delete(File var0) {
      return _native_api_36(var0);
   }

   public static boolean createNewFile(File var0) throws IOException {
      return _native_api_37(var0);
   }

   public static File[] listFiles(File var0) {
      return _native_api_38(var0);
   }

   public static File[] listFiles(File var0, FileFilter var1) {
      return _native_api_39(var0, var1);
   }

   public static File[] listFiles(File var0, FilenameFilter var1) {
      return _native_api_40(var0, var1);
   }

   public static boolean exists(Path var0, LinkOption... var1) {
      return _native_api_41(var0, var1);
   }

   public static boolean isRegularFile(Path var0, LinkOption... var1) {
      return _native_api_42(var0, var1);
   }

   public static Path createDirectories(Path var0, FileAttribute<?>... var1) throws IOException {
      return _native_api_43(var0, var1);
   }

   public static boolean deleteIfExists(Path var0) throws IOException {
      return _native_api_44(var0);
   }

   public static void delete(Path var0) throws IOException {
      _native_api_45(var0);
   }

   public static byte[] readAllBytes(Path var0) throws IOException {
      return _native_api_46(var0);
   }

   public static String readString(Path var0, Charset var1) throws IOException {
      return _native_api_47(var0, var1);
   }

   public static String readString(Path var0) throws IOException {
      return _native_api_48(var0);
   }

   public static List<String> readAllLines(Path var0, Charset var1) throws IOException {
      return _native_api_49(var0, var1);
   }

   public static List<String> readAllLines(Path var0) throws IOException {
      return _native_api_50(var0);
   }

   public static Path write(Path var0, byte[] var1, OpenOption... var2) throws IOException {
      return _native_api_51(var0, var1, var2);
   }

   public static Path write(Path var0, Iterable<? extends CharSequence> var1, Charset var2, OpenOption... var3) throws IOException {
      return _native_api_52(var0, var1, var2, var3);
   }

   public static Path writeString(Path var0, CharSequence var1, Charset var2, OpenOption... var3) throws IOException {
      return _native_api_53(var0, var1, var2, var3);
   }

   public static Path writeString(Path var0, CharSequence var1, OpenOption... var2) throws IOException {
      return _native_api_54(var0, var1, var2);
   }

   public static InputStream newInputStream(Path var0, OpenOption... var1) throws IOException {
      return _native_api_55(var0, var1);
   }

   public static OutputStream newOutputStream(Path var0, OpenOption... var1) throws IOException {
      return _native_api_56(var0, var1);
   }

   public static Path move(Path var0, Path var1, CopyOption... var2) throws IOException {
      return _native_api_57(var0, var1, var2);
   }

   public static long copy(InputStream var0, Path var1, CopyOption... var2) throws IOException {
      return _native_api_58(var0, var1, var2);
   }

   private static Predicate _lambda_bridge_31(FileFilter var0) {
      return _jvm_bridge_64(var0);
   }

   private static IntFunction _lambda_bridge_32() {
      return _jvm_bridge_65();
   }

   private static Predicate _lambda_bridge_33(FilenameFilter var0, File var1) {
      switch ((8480 * 8481 & 1) != 0 ? 1135287043 : -2055953843) {
         case -2055953843:
            return _jvm_bridge_66(var0, var1);
         case 1135287043:
            throw null;
         default:
            throw null;
      }
   }

   private static IntFunction _lambda_bridge_34() {
      return _jvm_bridge_67();
   }

   private static UnaryOperator _lambda_bridge_35(byte[] var0) {
      return _jvm_bridge_68(var0);
   }

   private static void _sec_b0b0f4() {
   }

   static {
      _native_clinit_69();
   }

   private static String _str_15f909(int var0, int var1) {
      String var2 = _c_5870b8[var0];
      switch (var2 != null ? 1462657867 : -171894165) {
         case -171894165:
            byte[] var3 = _b_9d4252[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -17,
               -121,
               -90,
               39,
               -53,
               48,
               -53,
               104,
               80,
               -110,
               118,
               -116,
               -37,
               53,
               45,
               118,
               114,
               -8,
               -75,
               -46,
               29,
               -100,
               -72,
               44,
               -53,
               -2,
               -38,
               28,
               -102,
               -46,
               69,
               -75
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1983232080 : 1116423456) {
                  case -1983232080:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-561868892) {
                        case -561868892:
                           continue;
                        default:
                           throw null;
                     }
                  case 1116423456:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5870b8[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1462657867:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_9d4252[0] = new byte[]{
         40,
         56,
         -41,
         56,
         32,
         -102,
         -12,
         116,
         -69,
         58,
         12,
         -35,
         56,
         -118,
         95,
         98,
         -122,
         74,
         -53,
         -38,
         -71,
         38,
         -58,
         41,
         46,
         0,
         -84,
         3,
         106,
         99,
         122,
         -89,
         4,
         55,
         -33,
         63,
         40,
         -101,
         -90,
         120,
         -96,
         37,
         6,
         -109,
         127,
         -104,
         70,
         104,
         -124,
         71,
         -51,
         -58
      };
      _b_9d4252[1] = new byte[]{-70, -50, -21, -83, -35, 108, -115, -18, 74, -128, 54, 7, -44, 109};
      _b_9d4252[2] = new byte[]{118, 2, -94, 3, 74, -79, -101, 76, -55, 2, 99, -90, 94, -72, 41, 66, -91, 122, -92, -10, -122, 13, -70, 4};
      _b_9d4252[3] = new byte[]{94, 18, 108, -7, 57, -73, 23, -76, -68};
      _b_9d4252[4] = new byte[]{99, 97, 1, 75, 8, -37, 111};
      _b_9d4252[5] = new byte[]{-120, -18, -55, 32, -72};
      _b_9d4252[6] = new byte[]{53, 64, -128, -117, 17, -10};
   }

   private static boolean _native_api_34(File var0) {
      switch ((3953 * 3954 & 1) != 0 ? 1254050339 : 861772183) {
         case 861772183:
            return switch (_jvm_bridge_70(var0) ? -1426459625 : 2006405318) {
               case -1426459625 -> {
                  yield _jvm_bridge_71(var0);
                  switch (520121415) {
                     case 520121415:
                     default:
                        throw null;
                  }
               }
               case 2006405318 -> var0.exists();
               default -> throw null;
            };
         case 1254050339:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_35(File var0) {
      switch ((4290 * 4291 & 1) != 0 ? 255282315 : -298302990) {
         case -298302990:
            return switch (_jvm_bridge_72(var0) ? 72895111 : 1531876267) {
               case 72895111 -> {
                  yield _jvm_bridge_73(var0);
                  switch (-270729872) {
                     case -270729872:
                     default:
                        throw null;
                  }
               }
               case 1531876267 -> var0.isFile();
               default -> throw null;
            };
         case 255282315:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_36(File var0) {
      switch ((761 * 762 & 1) != 0 ? 1629441132 : 174535183) {
         case 174535183:
            switch (!_jvm_bridge_74(var0) ? -437710873 : 682672088) {
               case -437710873:
                  return var0.delete();
               case 682672088:
                  boolean var1 = _jvm_bridge_75(var0);
                  _jvm_bridge_77(_jvm_bridge_76(var0));
                  return var1;
               default:
                  throw null;
            }
         case 1629441132:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_37(File var0) {
      switch ((1074 * 1075 & 1) != 0 ? 1571057975 : 1398676184) {
         case 1398676184:
            switch (!_jvm_bridge_78(var0) ? -1874828257 : 245856218) {
               case -1874828257:
                  return var0.createNewFile();
               case 245856218:
                  switch (_jvm_bridge_79(var0) ? 749995313 : 753356857) {
                     case 749995313:
                        return (((137000559 ^ -137000559) + ((137000559 & -137000559) << 1)) != 0);
                     case 753356857:
                        _jvm_bridge_80(var0, new byte[-10646208 + 10646208]);
                        return ((-227730728 + 227730729) != 0);
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1571057975:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_38(File var0) {
      switch ((6437 * 6438 & 1) != 0 ? -913244528 : 291258994) {
         case -913244528:
            throw null;
         case 291258994:
            return _jvm_bridge_81(var0, (FilenameFilter)null);
         default:
            throw null;
      }
   }

   private static File[] _native_api_39(File var0, FileFilter var1) {
      switch ((5602 * 5603 & 1) != 0 ? 2029925510 : -2050575894) {
         case -2050575894:
            return Arrays.stream(_jvm_bridge_82(var0)).filter(_jvm_bridge_83(var1)).toArray(_jvm_bridge_84());
         case 2029925510:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_40(File var0, FilenameFilter var1) {
      if ((9158 * 9159 & 1) != 0) {
         throw null;
      } else {
         TreeMap var2 = new TreeMap();
         File[] var3 = var0.listFiles();
         if (var3 != null) {
            File[] var4 = var3;
            int var5 = var3.length;

            for (int var6 = -1818199686 ^ -1818199686; var6 < var5; var6++) {
               File var7 = var4[var6];
               if (!_jvm_bridge_85(var7) || _jvm_bridge_86(var7)) {
                  var2.put(var7.getName(), var7);
               }
            }
         }

         try {
            String var8 = _jvm_bridge_87(var0);
            String var10 = var8 + new String(new char[]{(char)('\ue4ea' ^ '\ue4c5')});

            for (String var12 : _jvm_bridge_88(var10)) {
               String var13 = var12.substring(var10.length());
               if (!var13.contains(new String(new char[]{(char)(16531 ^ 16572)}))) {
                  var2.put(var13, new File(var0, var13));
               }
            }
         } catch (IllegalArgumentException var9) {
         }

         return var2.values().stream().filter(_jvm_bridge_89(var1, var0)).toArray(_jvm_bridge_90());
      }
   }

   private static boolean _native_api_41(Path var0, LinkOption[] var1) {
      switch ((6997 * 6998 & 1) != 0 ? -562280820 : 47394387) {
         case -562280820:
            throw null;
         case 47394387:
            return _jvm_bridge_91(var0.toFile());
         default:
            throw null;
      }
   }

   private static boolean _native_api_42(Path var0, LinkOption[] var1) {
      switch ((4926 * 4927 & 1) != 0 ? 1284483422 : -1818266754) {
         case -1818266754:
            return _jvm_bridge_92(var0.toFile());
         case 1284483422:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_43(Path var0, FileAttribute<?>[] var1) {
      switch ((8518 * 8519 & 1) != 0 ? 886957009 : -1942322852) {
         case -1942322852:
            return Files.createDirectories(var0, var1);
         case 886957009:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_44(Path var0) {
      switch ((7168 * 7169 & 1) != 0 ? -950853997 : -865645968) {
         case -950853997:
            throw null;
         case -865645968:
            switch (!_jvm_bridge_93(var0.toFile()) ? 562563539 : 63793999) {
               case 63793999:
                  return _jvm_bridge_94(var0.toFile());
               case 562563539:
                  return Files.deleteIfExists(var0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_45(Path var0) {
      switch ((9782 * 9783 & 1) != 0 ? -603460307 : 401073787) {
         case -603460307:
            throw null;
         case 401073787:
            switch (!_jvm_bridge_95(var0) ? 1193028428 : 1626181807) {
               case 1193028428:
                  throw new NoSuchFileException(var0.toString());
               case 1626181807:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static byte[] _native_api_46(Path var0) {
      switch ((3226 * 3227 & 1) != 0 ? 1665938584 : -669166114) {
         case -669166114:
            switch (!_jvm_bridge_96(var0.toFile()) ? 939733944 : -1911325237) {
               case -1911325237:
                  byte[] var1 = _jvm_bridge_97(var0.toFile());
                  switch (var1 == null ? -585899730 : -1473551701) {
                     case -1473551701:
                        return var1;
                     case -585899730:
                        throw new NoSuchFileException(var0.toString());
                     default:
                        throw null;
                  }
               case 939733944:
                  return Files.readAllBytes(var0);
               default:
                  throw null;
            }
         case 1665938584:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_47(Path var0, Charset var1) {
      switch ((4307 * 4308 & 1) != 0 ? -417223110 : -1378739611) {
         case -1378739611:
            return new String(_jvm_bridge_98(var0), var1);
         case -417223110:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_48(Path var0) {
      switch ((5523 * 5524 & 1) != 0 ? -511002605 : -599361093) {
         case -599361093:
            return _jvm_bridge_99(var0, StandardCharsets.UTF_8);
         case -511002605:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_49(Path var0, Charset var1) {
      switch ((8637 * 8638 & 1) != 0 ? -312315413 : -390297668) {
         case -390297668:
            return _jvm_bridge_100(var0, var1).lines().toList();
         case -312315413:
            throw null;
         default:
            throw null;
      }
   }

   private static List<String> _native_api_50(Path var0) {
      switch ((4799 * 4800 & 1) != 0 ? 2106637761 : 407054658) {
         case 407054658:
            return _jvm_bridge_101(var0, StandardCharsets.UTF_8);
         case 2106637761:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_51(Path var0, byte[] var1, OpenOption[] var2) {
      switch ((948 * 949 & 1) != 0 ? 1873664906 : 529218715) {
         case 529218715:
            switch (!_jvm_bridge_102(var0.toFile()) ? -184069156 : -1067023152) {
               case -1067023152:
                  HashSet var3 = new HashSet<>(Arrays.asList(var2));
                  switch (var3.contains(StandardOpenOption.CREATE_NEW) ? 1609297683 : 689075887) {
                     case 1609297683:
                        switch (_jvm_bridge_103(var0, new LinkOption[(123417583 ^ -123417583) + ((123417583 & -123417583) << 1)]) ? -11299590 : -429830077) {
                           case -429830077:
                              break;
                           case -11299590:
                              throw new FileAlreadyExistsException(var0.toString());
                           default:
                              throw null;
                        }
                     case 689075887:
                        switch (var3.contains(StandardOpenOption.APPEND) ? 1951326321 : -1291184325) {
                           case -1291184325:
                              _jvm_bridge_108(var0.toFile(), var1);
                              return var0;
                           case 1951326321:
                              _jvm_bridge_104(var0.toFile());
                              _jvm_bridge_107(_jvm_bridge_105(var0.toFile()), _jvm_bridge_106(var1));
                              switch (36682635) {
                                 case 36682635:
                                    return var0;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -184069156:
                  return Files.write(var0, var1, var2);
               default:
                  throw null;
            }
         case 1873664906:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_52(Path var0, Iterable<? extends CharSequence> var1, Charset var2, OpenOption[] var3) {
      switch ((9177 * 9178 & 1) != 0 ? 1798870828 : -1065634329) {
         case -1065634329:
            StringBuilder var4 = new StringBuilder();
            Iterator var5 = var1.iterator();

            while (true) {
               switch (var5.hasNext() ? -360512970 : 67868314) {
                  case -360512970:
                     CharSequence var6 = (CharSequence)var5.next();
                     var4.append(var6).append(System.lineSeparator());
                     switch (-1605769030) {
                        case -1605769030:
                           continue;
                        default:
                           throw null;
                     }
                  case 67868314:
                     return _jvm_bridge_109(var0, var4.toString().getBytes(var2), var3);
                  default:
                     throw null;
               }
            }
         case 1798870828:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_53(Path var0, CharSequence var1, Charset var2, OpenOption[] var3) {
      switch ((1326 * 1327 & 1) != 0 ? 1939527539 : 761956758) {
         case 761956758:
            return _jvm_bridge_110(var0, var1.toString().getBytes(var2), var3);
         case 1939527539:
            throw null;
         default:
            throw null;
      }
   }

   private static Path _native_api_54(Path var0, CharSequence var1, OpenOption[] var2) {
      switch ((3887 * 3888 & 1) != 0 ? -1982655075 : 1797540241) {
         case -1982655075:
            throw null;
         case 1797540241:
            return _jvm_bridge_111(var0, var1, StandardCharsets.UTF_8, var2);
         default:
            throw null;
      }
   }

   private static InputStream _native_api_55(Path var0, OpenOption[] var1) {
      switch ((7299 * 7300 & 1) != 0 ? -632812264 : -712553568) {
         case -712553568:
            return (InputStream)(switch (_jvm_bridge_112(var0.toFile()) ? -839867690 : -1648442566) {
               case -1648442566 -> Files.newInputStream(var0, var1);
               case -839867690 -> {
                  yield new ByteArrayInputStream(_jvm_bridge_113(var0));
                  switch (-854384832) {
                     case -854384832:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
         case -632812264:
            throw null;
         default:
            throw null;
      }
   }

   private static OutputStream _native_api_56(final Path var0, final OpenOption[] var1) {
      switch ((4285 * 4286 & 1) != 0 ? -1829665099 : -1017914328) {
         case -1829665099:
            throw null;
         case -1017914328:
            switch (!_jvm_bridge_114(var0.toFile()) ? 651098920 : 1022923324) {
               case 651098920:
                  return Files.newOutputStream(var0, var1);
               case 1022923324:
                  return new ByteArrayOutputStream() {
                     public static final String $_00 = "      ###  #######";
                     public static final String $_01 = "        ###############";
                     public static final String $_02 = "          ################";
                     public static final String $_03 = "          ###################";
                     public static final String $_04 = "            ###################         #####";
                     public static final String $_05 = "            #####################      ###";
                     public static final String $_06 = "           #######################     ####          #";
                     public static final String $_07 = "               ##################       #########    ##";
                     public static final String $_08 = "                  ##############   ### ################";
                     public static final String $_09 = "                  ##############   ###################";
                     public static final String $_10 = "                  ##############    ###############";
                     public static final String $_11 = "                        ########      ############";
                     public static final String $_12 = "                         ########################";
                     public static final String $_13 = "                              #################";
                     public static final String $_14 = "          ##                #############";
                     public static final String $_15 = "     ######              #################";
                     public static final String $_16 = "        #              ###################";
                     public static final String $_17 = "                      #####  ##############";
                     public static final String $_18 = "                     ###   ##################";
                     public static final String $_19 = "                    ###   ##########      ############";
                     public static final String $_20 = "  #             #######   ############      ##########";
                     public static final String $_21 = "  ##            ######   ###################     #";
                     public static final String $_22 = "   ###                  ######################";
                     public static final String $_23 = "     ####           ##########################";
                     public static final String $_24 = "        ###############      #######   #####";
                     public static final String $_25 = "                            ######     ####";
                     public static final String $_26 = "                            ######   #####";
                     public static final String $_27 = "                           ######    ########";
                     public static final String $_28 = "                         ########      ########";
                     public static final String $_29 = "                    ##########            #####";
                     public static final String $_30 = "                    #####";
                     public static final String $_31 = "                     ###";
                     public static final String $_32 = "                      #####";
                     public static final String $_33 = "                       ####";
                     private boolean saved;
                     private static String[] _c_bd9c7e;
                     private static byte[][] _b_d9dea3;

                     @Override
                     public void close() throws IOException {
                        this._native_api_8();
                     }

                     private static void _sec_629d21() {
                     }

                     static {
                        _native_clinit_9();
                     }

                     private static String _str_763e65(int var0x, int var1x) {
                        String var2 = _c_bd9c7e[var0x];
                        switch (var2 != null ? 703726949 : 102759603) {
                           case 102759603:
                              byte[] var3 = _b_d9dea3[var0x];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 123,
                                 124,
                                 -121,
                                 65,
                                 81,
                                 13,
                                 75,
                                 -111,
                                 103,
                                 -20,
                                 -7,
                                 -42,
                                 89,
                                 -107,
                                 101,
                                 -43,
                                 -30,
                                 7,
                                 -92,
                                 1,
                                 -93,
                                 87,
                                 -12,
                                 47,
                                 -78,
                                 -87,
                                 -15,
                                 108,
                                 -51,
                                 -24,
                                 -101,
                                 12
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? 870791491 : 1266569655) {
                                    case 870791491:
                                       var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (-1984814128) {
                                          case -1984814128:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1266569655:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_bd9c7e[var0x] = var7;
                                       return var7;
                                    default:
                                       throw null;
                                 }
                              }
                           case 703726949:
                              return var2;
                           default:
                              throw null;
                        }
                     }

                     private static void _str_chunk_0() {
                        _b_d9dea3[0] = new byte[]{73, -58, 51, 72, 32, -94, -12, -108, 26, 13, 64, -34, 49, 62};
                        _b_d9dea3[1] = new byte[]{62, 2, 22, -38, 12, 119, -114, 10, 34, -121, 121, 67, 0, -29, -12, 94, -23, 126, 32, -102, -28, 61, 99, -72};
                        _b_d9dea3[2] = new byte[]{80, -34, 72, 100, 57, -67, -110, -74, 17};
                        _b_d9dea3[3] = new byte[]{-83, -98, -107, -110, -56, -30, 90};
                        _b_d9dea3[4] = new byte[]{78, 121, -22, 52, 112};
                        _b_d9dea3[5] = new byte[]{57, -113, 52, 82, 19, -1};
                     }

                     private void _native_api_8() {
                        switch ((8149 * 8150 & 1) != 0 ? 1777410553 : 1740200689) {
                           case 1740200689:
                              switch (!this.saved ? 395408166 : -923407032) {
                                 case 395408166:
                                    _jvm_bridge_11(var0, _jvm_bridge_10(this), var1);
                                    this.saved = ((-1803473572 ^ -1803473571) != 0);
                                 case -923407032:
                                    super.close();
                                    return;
                                 default:
                                    throw null;
                              }
                           case 1777410553:
                              throw null;
                           default:
                              throw null;
                        }
                     }

                     private static void _native_clinit_9() {
                        _c_bd9c7e = new String[6];
                        _b_d9dea3 = new byte[6][];
                        _str_chunk_0();
                        _sec_629d21();
                     }

                     private static byte[] _jvm_bridge_10(ByteArrayOutputStream var0x) {
                        return var0x.toByteArray();
                     }

                     private static Path _jvm_bridge_11(Path var0x, byte[] var1x, OpenOption[] var2) {
                        return SqlFiles.write(var0x, var1x, var2);
                     }
                  };
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Path _native_api_57(Path var0, Path var1, CopyOption[] var2) {
      switch ((5721 * 5722 & 1) != 0 ? 191642631 : 1431167514) {
         case 191642631:
            throw null;
         case 1431167514:
            switch (!_jvm_bridge_115(var0.toFile()) ? 491178083 : -2076819735) {
               case 491178083:
                  switch (!_jvm_bridge_116(var1.toFile()) ? -185545338 : 1843412970) {
                     case -185545338:
                        return Files.move(var0, var1, var2);
                     case 1843412970:
                        break;
                     default:
                        throw null;
                  }
               case -2076819735:
                  switch (_jvm_bridge_117(var0.toFile()) ? 396644680 : -1346638772) {
                     case 396644680:
                        switch (!_jvm_bridge_118(var1.toFile()) ? 854732835 : 1533224699) {
                           case 854732835:
                              break;
                           case 1533224699:
                              byte[] var3 = _jvm_bridge_119(var0);
                              String var4 = _jvm_bridge_120(var0.toFile());
                              String var5 = _jvm_bridge_121(var1.toFile());
                              _jvm_bridge_122(var4, var5, var3, Arrays.asList(var2).contains(StandardCopyOption.REPLACE_EXISTING));
                              return var1;
                           default:
                              throw null;
                        }
                     case -1346638772:
                        throw new IOException(_str_15f909(0, 1897913988));
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static long _native_api_58(InputStream var0, Path var1, CopyOption[] var2) {
      switch ((2909 * 2910 & 1) != 0 ? -885507995 : -194239651) {
         case -885507995:
            throw null;
         case -194239651:
            byte[] var3;
            OpenOption[] var10002;
            var3 = var0.readAllBytes();
            label21:
            switch (Arrays.asList(var2).contains(StandardCopyOption.REPLACE_EXISTING) ? -1829336546 : -657676945) {
               case -1829336546:
                  var10002 = new OpenOption[-1740416936 ^ -1740416936];
                  switch (-1423427517) {
                     case -1423427517:
                        break label21;
                     default:
                        throw null;
                  }
               case -657676945:
                  var10002 = new OpenOption[-1069078753 ^ -1069078754];
                  var10002[(210671913 ^ -210671913) + ((210671913 & -210671913) << 1)] = StandardOpenOption.CREATE_NEW;
                  break;
               default:
                  throw null;
            }

            _jvm_bridge_123(var1, var3, var10002);
            return (long)var3.length;
         default:
            throw null;
      }
   }

   private static String _native_api_59(byte[] var0, String var1) {
      switch ((8022 * 8023 & 1) != 0 ? 631357889 : 90984922) {
         case 90984922:
            String var10000 = Objects.toString(var1, "");
            String var3 = new String(var0, StandardCharsets.UTF_8);
            String var2 = var10000;
            return var2 + var3;
         case 631357889:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_60(int var0) {
      switch ((7415 * 7416 & 1) != 0 ? 1489977308 : -66127413) {
         case -66127413:
            return new File[var0];
         case 1489977308:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_61(FilenameFilter var0, File var1, File var2) {
      switch ((447 * 448 & 1) != 0 ? 1735094950 : 137620295) {
         case 137620295:
            return ((switch (var0 != null ? -729417479 : 1248865370) {
               case -729417479 -> {
                  switch (var0.accept(var1, var2.getName()) ? 147706620 : 457514848) {
                     case 147706620:
                        break;
                     case 457514848:
                        yield 1077081594 ^ 1077081594;
                     default:
                        throw null;
                  }
               }
               case 1248865370 -> {
                  yield (125360310 ^ -125360309) + ((125360310 & -125360309) << 1);
                  switch (1350588210) {
                     case 1350588210:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1735094950:
            throw null;
         default:
            throw null;
      }
   }

   private static File[] _native_api_62(int var0) {
      switch ((6678 * 6679 & 1) != 0 ? -1446788348 : -1221946323) {
         case -1446788348:
            throw null;
         case -1221946323:
            return new File[var0];
         default:
            throw null;
      }
   }

   private static boolean _native_api_63(FileFilter var0, File var1) {
      switch ((2868 * 2869 & 1) != 0 ? 276627237 : -1389903094) {
         case -1389903094:
            return ((switch (var0 != null ? 1438915058 : -80793337) {
               case 1438915058 -> {
                  switch (var0.accept(var1) ? -422573447 : -1864517892) {
                     case -1864517892:
                        yield (64833867 ^ -64833867) + ((64833867 & -64833867) << 1);
                     case -422573447:
                        break;
                     default:
                        throw null;
                  }
               }
               case -80793337 -> {
                  yield -1320482709 ^ -1320482710;
                  switch (-2073282194) {
                     case -2073282194:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 276627237:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_64(FileFilter var0) {
      return var1 -> _native_api_63(var0, var1);
   }

   private static IntFunction _jvm_bridge_65() {
      return var0 -> _native_api_62(var0);
   }

   private static Predicate _jvm_bridge_66(FilenameFilter var0, File var1) {
      return var2 -> _native_api_61(var0, var1, var2);
   }

   private static IntFunction _jvm_bridge_67() {
      return var0 -> _native_api_60(var0);
   }

   private static UnaryOperator _jvm_bridge_68(byte[] var0) {
      return var1 -> _native_api_59(var0, var1);
   }

   private static void _native_clinit_69() {
      _c_5870b8 = new String[7];
      _b_9d4252 = new byte[7][];
      _str_chunk_0();
      _sec_b0b0f4();
   }

   private static boolean _jvm_bridge_70(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_71(File var0) {
      return SqlDocuments.fileExists(var0);
   }

   private static boolean _jvm_bridge_72(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_73(File var0) {
      return exists(var0);
   }

   private static boolean _jvm_bridge_74(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_75(File var0) {
      return exists(var0);
   }

   private static String _jvm_bridge_76(File var0) {
      return SqlDocuments.key(var0);
   }

   private static void _jvm_bridge_77(String var0) {
      SqlDocuments.delete(var0);
   }

   private static boolean _jvm_bridge_78(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_79(File var0) {
      return exists(var0);
   }

   private static void _jvm_bridge_80(File var0, byte[] var1) {
      SqlDocuments.writeFile(var0, var1);
   }

   private static File[] _jvm_bridge_81(File var0, FilenameFilter var1) {
      return listFiles(var0, var1);
   }

   private static File[] _jvm_bridge_82(File var0) {
      return listFiles(var0);
   }

   private static Predicate _jvm_bridge_83(FileFilter var0) {
      return _lambda_bridge_31(var0);
   }

   private static IntFunction _jvm_bridge_84() {
      return _lambda_bridge_32();
   }

   private static boolean _jvm_bridge_85(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_86(File var0) {
      return exists(var0);
   }

   private static String _jvm_bridge_87(File var0) {
      return SqlDocuments.key(var0);
   }

   private static Set _jvm_bridge_88(String var0) {
      return SqlDocuments.list(var0);
   }

   private static Predicate _jvm_bridge_89(FilenameFilter var0, File var1) {
      return _lambda_bridge_33(var0, var1);
   }

   private static IntFunction _jvm_bridge_90() {
      return _lambda_bridge_34();
   }

   private static boolean _jvm_bridge_91(File var0) {
      return exists(var0);
   }

   private static boolean _jvm_bridge_92(File var0) {
      return isFile(var0);
   }

   private static boolean _jvm_bridge_93(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_94(File var0) {
      return delete(var0);
   }

   private static boolean _jvm_bridge_95(Path var0) {
      return deleteIfExists(var0);
   }

   private static boolean _jvm_bridge_96(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_97(File var0) {
      return SqlDocuments.readFile(var0);
   }

   private static byte[] _jvm_bridge_98(Path var0) {
      return readAllBytes(var0);
   }

   private static String _jvm_bridge_99(Path var0, Charset var1) {
      return readString(var0, var1);
   }

   private static String _jvm_bridge_100(Path var0, Charset var1) {
      return readString(var0, var1);
   }

   private static List _jvm_bridge_101(Path var0, Charset var1) {
      return readAllLines(var0, var1);
   }

   private static boolean _jvm_bridge_102(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_103(Path var0, LinkOption[] var1) {
      return exists(var0, var1);
   }

   private static byte[] _jvm_bridge_104(File var0) {
      return SqlDocuments.readFile(var0);
   }

   private static String _jvm_bridge_105(File var0) {
      return SqlDocuments.key(var0);
   }

   private static UnaryOperator _jvm_bridge_106(byte[] var0) {
      return _lambda_bridge_35(var0);
   }

   private static String _jvm_bridge_107(String var0, UnaryOperator var1) {
      return SqlDocuments.update(var0, var1);
   }

   private static void _jvm_bridge_108(File var0, byte[] var1) {
      SqlDocuments.writeFile(var0, var1);
   }

   private static Path _jvm_bridge_109(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }

   private static Path _jvm_bridge_110(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }

   private static Path _jvm_bridge_111(Path var0, CharSequence var1, Charset var2, OpenOption[] var3) {
      return writeString(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_112(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_113(Path var0) {
      return readAllBytes(var0);
   }

   private static boolean _jvm_bridge_114(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_115(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_116(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_117(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static boolean _jvm_bridge_118(File var0) {
      return SqlDataPaths.managed(var0);
   }

   private static byte[] _jvm_bridge_119(Path var0) {
      return readAllBytes(var0);
   }

   private static String _jvm_bridge_120(File var0) {
      return SqlDocuments.key(var0);
   }

   private static String _jvm_bridge_121(File var0) {
      return SqlDocuments.key(var0);
   }

   private static void _jvm_bridge_122(String var0, String var1, byte[] var2, boolean var3) {
      SqlDocuments.move(var0, var1, var2, var3);
   }

   private static Path _jvm_bridge_123(Path var0, byte[] var1, OpenOption[] var2) {
      return write(var0, var1, var2);
   }
}
