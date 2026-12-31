# JArt | Geometric Raster Rendering

A Java drawing exercise that constructs geometric shapes, rasterizes them into a pixel image, and exports the resulting artwork as PNG using standard Java libraries.

![Example generated artwork](image.png)

## Quick start

Requires a JDK. No external dependencies are required.

```bash
git clone https://github.com/oldvibe/jart.git
cd jart
mkdir -p build
javac -d build Main.java geometrical_shapes/*.java
java -cp build Main
```

The demo writes `image.png` in the current directory, replacing the existing sample. It creates a 1,000 × 1,000 pixel canvas containing a rectangle, triangle and 50 randomly positioned circles; the output varies each run.

## Object-oriented design

```mermaid
flowchart TD
    A[Main] --> B[Drawable shapes]
    B --> C[Displayable interface]
    C --> D[Image]
    D --> E[PNG file]
```

| Type | Role |
| --- | --- |
| [Drawable](geometrical_shapes/Drawable.java) | Common shape-drawing and color interface |
| [Displayable](geometrical_shapes/Displayable.java) | Pixel display and output contract |
| [Image](geometrical_shapes/Image.java) | Image buffer and file export |
| [Point](geometrical_shapes/Point.java), [Line](geometrical_shapes/Line.java) | Basic coordinate and segment primitives |
| [Rectangle](geometrical_shapes/Rectangle.java), [Triangle](geometrical_shapes/Triangle.java), [Circle](geometrical_shapes/Circle.java) | Geometric primitives |

Shapes depend on a display abstraction instead of the concrete image representation, demonstrating Java interfaces and composition.

## Verification

Compile the sources and open the generated PNG. There is no automated test suite committed. This is an educational team project rather than a general-purpose graphics library; contributor history is preserved in Git.
