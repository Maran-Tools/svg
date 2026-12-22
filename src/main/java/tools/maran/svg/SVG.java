package tools.maran.svg;

/// Contract for SVG path providers.
/// Implementations provide a single SVG path via [#path()].
///
/// @author Marius Hanl
@FunctionalInterface
public interface SVG {

    /// Returns the SVG path (e.g. `"M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z"`).
    ///
    /// @return the SVG path
    /// @see <a href="https://www.w3.org/TR/SVG2/paths.html#DProperty">SVG path data (`d` attribute)</a>
    String path();

}
