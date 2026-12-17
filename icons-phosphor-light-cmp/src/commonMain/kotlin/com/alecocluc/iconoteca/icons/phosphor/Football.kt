package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Football: ImageVector
    get() {
        if (_Football != null) {
            return _Football!!
        }
        _Football = ImageVector.Builder(
            name = "Football",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.09f, 54.22f)
                arcToRelative(30.92f, 30.92f, 0f, false, false, -25.31f, -25.31f)
                curveToRelative(-32f, -5.42f, -92.28f, -7.91f, -136.53f, 36.34f)
                reflectiveCurveTo(23.49f, 169.78f, 28.91f, 201.78f)
                arcToRelative(30.92f, 30.92f, 0f, false, false, 25.31f, 25.31f)
                arcToRelative(205f, 205f, 0f, false, false, 34f, 2.91f)
                curveToRelative(31.69f, 0f, 71.12f, -7.88f, 102.49f, -39.25f)
                curveTo(235f, 146.5f, 232.51f, 86.22f, 227.09f, 54.22f)
                close()
                moveTo(167.44f, 37.9f)
                arcToRelative(194f, 194f, 0f, false, true, 32.33f, 2.83f)
                arcToRelative(18.93f, 18.93f, 0f, false, true, 15.5f, 15.5f)
                arcToRelative(187f, 187f, 0f, false, true, 2.6f, 41.21f)
                lineToRelative(-59.31f, -59.3f)
                curveTo(161.45f, 38f, 164.4f, 37.9f, 167.44f, 37.9f)
                close()
                moveTo(56.23f, 215.27f)
                arcToRelative(18.93f, 18.93f, 0f, false, true, -15.5f, -15.5f)
                arcToRelative(187f, 187f, 0f, false, true, -2.6f, -41.21f)
                lineToRelative(59.31f, 59.31f)
                arcTo(187f, 187f, 0f, false, true, 56.23f, 215.27f)
                close()
                moveToRelative(126f, -33f)
                curveToRelative(-11.92f, 11.91f, -34.24f, 28.54f, -69.46f, 34f)
                lineTo(39.72f, 143.19f)
                curveToRelative(5.47f, -35.22f, 22.1f, -57.54f, 34f, -69.46f)
                reflectiveCurveTo(108f, 45.2f, 143.2f, 39.73f)
                lineToRelative(73.08f, 73.08f)
                curveTo(210.81f, 148f, 194.18f, 170.35f, 182.27f, 182.27f)
                close()
                moveTo(164.22f, 91.78f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineTo(148.48f, 116f)
                lineToRelative(7.75f, 7.75f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(140f, 124.49f)
                lineTo(124.49f, 140f)
                lineToRelative(7.75f, 7.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(116f, 148.48f)
                lineToRelative(-15.75f, 15.74f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, -8.48f)
                lineTo(107.52f, 140f)
                lineToRelative(-7.75f, -7.75f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineToRelative(7.76f, 7.75f)
                lineToRelative(15.5f, -15.5f)
                lineToRelative(-7.75f, -7.76f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineToRelative(7.75f, 7.75f)
                lineToRelative(15.75f, -15.74f)
                arcTo(6f, 6f, 0f, false, true, 164.22f, 91.78f)
                close()
            }
        }.build()
        return _Football!!
    }

@Suppress("ObjectPropertyName")
private var _Football: ImageVector? = null
