package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Ask: ImageVector
    get() {
        if (_Ask != null) {
            return _Ask!!
        }
        _Ask = ImageVector.Builder(
            name = "Ask",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                curveTo(8.414f, 11f, 8.75f, 11.336f, 8.75f, 11.75f)
                curveTo(8.75f, 12.164f, 8.414f, 12.5f, 8f, 12.5f)
                curveTo(7.586f, 12.5f, 7.25f, 12.164f, 7.25f, 11.75f)
                curveTo(7.25f, 11.336f, 7.586f, 11f, 8f, 11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4f)
                curveTo(9.262f, 4f, 10.25f, 4.988f, 10.25f, 6.25f)
                curveTo(10.25f, 7.333f, 9.68352f, 7.89752f, 9.22852f, 8.35352f)
                curveTo(8.82052f, 8.76052f, 8.5f, 9.082f, 8.5f, 9.75f)
                curveTo(8.5f, 10.026f, 8.276f, 10.25f, 8f, 10.25f)
                curveTo(7.724f, 10.25f, 7.5f, 10.026f, 7.5f, 9.75f)
                curveTo(7.5f, 8.667f, 8.06648f, 8.10248f, 8.52148f, 7.64648f)
                curveTo(8.92948f, 7.23948f, 9.25f, 6.918f, 9.25f, 6.25f)
                curveTo(9.25f, 5.538f, 8.712f, 5f, 8f, 5f)
                curveTo(7.288f, 5f, 6.75f, 5.538f, 6.75f, 6.25f)
                curveTo(6.75f, 6.526f, 6.526f, 6.75f, 6.25f, 6.75f)
                curveTo(5.974f, 6.75f, 5.75f, 6.526f, 5.75f, 6.25f)
                curveTo(5.75f, 4.988f, 6.738f, 4f, 8f, 4f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                curveTo(11.866f, 1f, 14.999f, 4.13499f, 14.999f, 8.00098f)
                curveTo(14.999f, 11.867f, 11.865f, 15.001f, 7.99902f, 15.001f)
                curveTo(6.72402f, 15.001f, 5.52612f, 14.6585f, 4.49512f, 14.0615f)
                lineTo(1.7666f, 14.9707f)
                curveTo(1.70669f, 14.9906f, 1.64491f, 15.001f, 1.58301f, 15.001f)
                curveTo(1.43501f, 15.001f, 1.28969f, 14.9449f, 1.17969f, 14.8389f)
                curveTo(1.02386f, 14.6889f, 0.964466f, 14.4647f, 1.02344f, 14.2568f)
                lineTo(1.85254f, 11.3506f)
                curveTo(1.30871f, 10.3547f, 1f, 9.21279f, 1f, 8f)
                curveTo(1f, 4.134f, 4.134f, 1f, 8f, 1f)
                close()
                moveTo(8.00098f, 2.00098f)
                curveTo(4.693f, 2.00099f, 2.00099f, 4.693f, 2.00098f, 8.00098f)
                curveTo(2.00098f, 9.00398f, 2.25345f, 9.99707f, 2.73145f, 10.8721f)
                lineTo(2.92676f, 11.2324f)
                lineTo(2.20117f, 13.7725f)
                lineTo(4.17871f, 13.1133f)
                lineTo(4.60742f, 12.9697f)
                lineTo(4.99707f, 13.1963f)
                curveTo(5.90503f, 13.7222f, 6.94407f, 14f, 8f, 14f)
                lineTo(8.00098f, 14.001f)
                curveTo(11.309f, 14.001f, 14.001f, 11.309f, 14.001f, 8.00098f)
                curveTo(14.001f, 4.69299f, 11.309f, 2.00098f, 8.00098f, 2.00098f)
                close()
            }
        }.build()
        return _Ask!!
    }

@Suppress("ObjectPropertyName")
private var _Ask: ImageVector? = null
