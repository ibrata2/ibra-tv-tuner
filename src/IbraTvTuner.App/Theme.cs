using System.Windows;
using System.Windows.Media;

namespace IbraTvTuner.App;

/// <summary>IBRA glass colours: night = black with a touch of red, day = white with a touch of red.</summary>
public static class Theme
{
    public static bool IsDark { get; private set; } = true;

    private static readonly (string Key, string Dark, string Light)[] Palette =
    {
        ("Bg", "#0B0B0D", "#F7F7F9"),
        ("Panel", "#D9161619", "#E6FFFFFF"),
        ("Panel2", "#1F1F24", "#F3F3F6"),
        ("Line", "#2F2A2C", "#E6E1E3"),
        ("Text", "#F5F5F5", "#17171A"),
        ("Muted", "#A1A1AA", "#6B6B76"),
        ("Accent", "#FF3344", "#E60012"),
        ("AccentDark", "#E60012", "#E60012"),
        ("OnAccent", "#FFFFFF", "#FFFFFF"),
        ("Danger", "#F87171", "#DC2626"),
        ("DangerBg", "#3B1218", "#FDE8EA"),
        ("Ok", "#4ADE80", "#16A34A"),
        ("Warn", "#FBBF24", "#B45309"),
        ("Side", "#E60F0F12", "#F2FFFFFF"),
        ("Top", "#B3121215", "#D9FFFFFF"),
        ("Input", "#0F0F12", "#FFFFFF"),
        ("Alt", "#1A1A1E", "#FAF7F8"),
    };

    public static void Apply(bool dark)
    {
        IsDark = dark;
        var r = Application.Current.Resources;
        foreach (var (key, d, l) in Palette)
        {
            var b = new SolidColorBrush((Color)ColorConverter.ConvertFromString(dark ? d : l));
            b.Freeze();
            r[key] = b;
        }
        var bg = (Color)ColorConverter.ConvertFromString(dark ? "#0B0B0D" : "#F7F7F9");
        r["BgColor"] = bg;
        var g = new LinearGradientBrush { StartPoint = new Point(0, 0), EndPoint = new Point(1, 1) };
        if (dark)
        {
            g.GradientStops.Add(new GradientStop((Color)ColorConverter.ConvertFromString("#0B0B0D"), 0));
            g.GradientStops.Add(new GradientStop((Color)ColorConverter.ConvertFromString("#120709"), 0.6));
            g.GradientStops.Add(new GradientStop((Color)ColorConverter.ConvertFromString("#2A0508"), 1));
        }
        else
        {
            g.GradientStops.Add(new GradientStop((Color)ColorConverter.ConvertFromString("#FFFFFF"), 0));
            g.GradientStops.Add(new GradientStop((Color)ColorConverter.ConvertFromString("#F7F5F6"), 0.6));
            g.GradientStops.Add(new GradientStop((Color)ColorConverter.ConvertFromString("#FCE4E7"), 1));
        }
        g.Freeze();
        r["WindowBg"] = g;
    }
}
