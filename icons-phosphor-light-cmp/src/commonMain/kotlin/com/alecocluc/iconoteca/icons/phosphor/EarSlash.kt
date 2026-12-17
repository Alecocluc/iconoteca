package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.EarSlash: ImageVector
    get() {
        if (_EarSlash != null) {
            return _EarSlash!!
        }
        _EarSlash = ImageVector.Builder(
            name = "EarSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(55.72f, 57.41f)
                arcTo(85.34f, 85.34f, 0f, false, false, 42f, 104f)
                curveToRelative(0f, 32.64f, 12.12f, 44.33f, 21.85f, 53.71f)
                curveTo(71.76f, 165.34f, 78f, 171.36f, 78f, 188f)
                arcToRelative(50.06f, 50.06f, 0f, false, false, 50f, 50f)
                curveToRelative(14.34f, 0f, 26.66f, -6.12f, 36.63f, -18.18f)
                arcToRelative(6f, 6f, 0f, false, false, -9.26f, -7.64f)
                curveTo(147.69f, 221.48f, 138.74f, 226f, 128f, 226f)
                arcToRelative(38f, 38f, 0f, false, true, -38f, -38f)
                curveToRelative(0f, -21.74f, -9.06f, -30.48f, -17.82f, -38.92f)
                curveTo(62.83f, 140.06f, 54f, 131.55f, 54f, 104f)
                arcTo(73.4f, 73.4f, 0f, false, true, 64.12f, 66.65f)
                lineTo(84.49f, 89.06f)
                arcTo(46f, 46f, 0f, false, false, 82f, 104f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(36.39f, 36.39f, 0f, false, true, 0.26f, -4.19f)
                lineToRelative(45.15f, 49.66f)
                arcTo(39.33f, 39.33f, 0f, false, false, 138f, 160f)
                arcToRelative(22f, 22f, 0f, false, false, 29.71f, 20.6f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveToRelative(97.64f, 125.25f)
                lineToRelative(7.78f, 8.55f)
                arcTo(10f, 10f, 0f, false, true, 150.08f, 161.21f)
                close()
                moveTo(81.83f, 38.38f)
                arcToRelative(6f, 6f, 0f, false, true, 2.07f, -8.22f)
                arcTo(86f, 86f, 0f, false, true, 214f, 104f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcTo(74f, 74f, 0f, false, false, 90.06f, 40.45f)
                arcTo(6f, 6f, 0f, false, true, 81.83f, 38.38f)
                close()
                moveToRelative(76.83f, 78.87f)
                arcTo(27.9f, 27.9f, 0f, false, false, 162f, 104f)
                arcToRelative(34f, 34f, 0f, false, false, -45f, -32.17f)
                arcToRelative(6f, 6f, 0f, false, true, -3.89f, -11.35f)
                arcTo(46f, 46f, 0f, false, true, 174f, 104f)
                arcToRelative(40f, 40f, 0f, false, true, -4.68f, 18.76f)
                arcToRelative(6f, 6f, 0f, true, true, -10.66f, -5.51f)
                close()
            }
        }.build()
        return _EarSlash!!
    }

@Suppress("ObjectPropertyName")
private var _EarSlash: ImageVector? = null
