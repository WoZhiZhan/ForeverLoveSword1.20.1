package net.wzz.forever_love_sword.util;


import net.minecraft.ChatFormatting;

public class RainbowText
{
  private static final ChatFormatting[] colour = new ChatFormatting[] {
          ChatFormatting.RED, ChatFormatting.GOLD, ChatFormatting.YELLOW, ChatFormatting.GREEN, ChatFormatting.AQUA, ChatFormatting.BLUE, ChatFormatting.LIGHT_PURPLE };
  private static final ChatFormatting[] colour2 = new ChatFormatting[] {
          ChatFormatting.RED, ChatFormatting.DARK_RED,ChatFormatting.YELLOW, ChatFormatting.GOLD, ChatFormatting.GOLD};
  private static final ChatFormatting[] colour3 = new ChatFormatting[] {
          ChatFormatting.AQUA, ChatFormatting.DARK_AQUA,ChatFormatting.BLUE, ChatFormatting.DARK_BLUE, ChatFormatting.WHITE, ChatFormatting.GRAY};
  public static String formatting(String input, ChatFormatting[] colours, double delay)
  {
    StringBuilder sb = new StringBuilder(input.length() * 3);
    if (delay <= 0.0D) {
      delay = 0.001D;
    }
    int offset = (int)Math.floor((System.currentTimeMillis() & 0x3FFF) / delay) % colours.length;
    for (int i = 0; i < input.length(); i++)
    {
      char c = input.charAt(i);
      sb.append(colours[((colours.length + i - offset) % colours.length)].toString());
      sb.append(c);
    }
    return sb.toString();
  }
  
  public static String makeColour(String input)
  {
    return formatting(input, colour, 80.0D);
  }
  public static String makeColour2(String input)
  {
    return formatting(input, colour2, 90.0D);
  }
  public static String makeColour3(String input)
  {
    return formatting(input, colour3, 100.0D);
  }
}