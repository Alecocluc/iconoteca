package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cat: ImageVector
    get() {
        if (_Cat != null) {
            return _Cat!!
        }
        _Cat = ImageVector.Builder(
            name = "Cat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.36f, 35.07f)
                arcToRelative(14f, 14f, 0f, false, false, -15.26f, 3f)
                lineToRelative(-0.29f, 0.3f)
                lineTo(187.42f, 59.58f)
                arcToRelative(109.16f, 109.16f, 0f, false, false, -118.84f, 0f)
                lineTo(50.19f, 38.41f)
                lineToRelative(-0.29f, -0.3f)
                arcTo(14f, 14f, 0f, false, false, 26f, 48f)
                verticalLineToRelative(88f)
                curveToRelative(0f, 51.83f, 45.76f, 94f, 102f, 94f)
                reflectiveCurveToRelative(102f, -42.17f, 102f, -94f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 221.36f, 35.07f)
                close()
                moveTo(218f, 136f)
                curveToRelative(0f, 43.38f, -37.16f, 79f, -84f, 81.81f)
                verticalLineTo(194.48f)
                lineToRelative(14.24f, -14.24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.49f)
                lineTo(128f, 183.51f)
                lineToRelative(-11.76f, -11.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.49f)
                lineTo(122f, 194.48f)
                verticalLineToRelative(23.33f)
                curveTo(75.16f, 215f, 38f, 179.38f, 38f, 136f)
                verticalLineTo(48f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 1.23f, -1.85f)
                arcToRelative(2.28f, 2.28f, 0f, false, true, 0.82f, -0.17f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 1.26f, 0.5f)
                lineToRelative(21.76f, 25f)
                arcToRelative(6f, 6f, 0f, false, false, 8.11f, 0.88f)
                arcTo(91.52f, 91.52f, 0f, false, true, 90f, 61.68f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                verticalLineTo(57.51f)
                arcToRelative(97.85f, 97.85f, 0f, false, true, 20f, -3.32f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                verticalLineTo(54.19f)
                arcToRelative(97.85f, 97.85f, 0f, false, true, 20f, 3.32f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                verticalLineTo(61.68f)
                arcToRelative(91.52f, 91.52f, 0f, false, true, 18.82f, 10.73f)
                arcToRelative(6f, 6f, 0f, false, false, 8.11f, -0.88f)
                lineToRelative(21.76f, -25f)
                arcTo(2f, 2f, 0f, false, true, 218f, 48f)
                close()
                moveTo(94f, 140f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 94f, 140f)
                close()
                moveToRelative(88f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 182f, 140f)
                close()
            }
        }.build()
        return _Cat!!
    }

@Suppress("ObjectPropertyName")
private var _Cat: ImageVector? = null
