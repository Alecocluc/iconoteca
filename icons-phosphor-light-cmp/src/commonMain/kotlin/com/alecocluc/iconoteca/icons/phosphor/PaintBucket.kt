package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaintBucket: ImageVector
    get() {
        if (_PaintBucket != null) {
            return _PaintBucket!!
        }
        _PaintBucket = ImageVector.Builder(
            name = "PaintBucket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.75f, 163.32f)
                arcToRelative(6f, 6f, 0f, false, false, -7.5f, 0f)
                curveTo(223.34f, 164f, 202f, 181.38f, 202f, 204f)
                arcToRelative(26f, 26f, 0f, false, false, 52f, 0f)
                curveTo(254f, 181.38f, 232.66f, 164f, 231.75f, 163.32f)
                close()
                moveTo(228f, 218f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                curveToRelative(0f, -11.88f, 8.79f, -22.55f, 14f, -27.83f)
                curveToRelative(5.21f, 5.28f, 14f, 16f, 14f, 27.83f)
                arcTo(14f, 14f, 0f, false, true, 228f, 218f)
                close()
                moveToRelative(0.24f, -98.76f)
                lineTo(120.76f, 11.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, 0f)
                lineToRelative(-42f, 42f)
                lineToRelative(-26f, -26f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, 8.48f)
                lineToRelative(26f, 26f)
                lineTo(16.44f, 107.59f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, 31.11f)
                lineToRelative(84.86f, 84.86f)
                arcToRelative(22f, 22f, 0f, false, false, 31.11f, 0f)
                lineToRelative(95.83f, -95.83f)
                arcTo(6f, 6f, 0f, false, false, 228.24f, 119.24f)
                close()
                moveTo(123.93f, 215.07f)
                arcToRelative(10f, 10f, 0f, false, true, -14.14f, 0f)
                lineTo(24.93f, 130.21f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -14.14f)
                lineTo(70.25f, 70.75f)
                lineToRelative(31.62f, 31.61f)
                arcToRelative(26f, 26f, 0f, false, false, 3.75f, 32f)
                arcToRelative(26f, 26f, 0f, false, false, 36.76f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(26f, 26f, 0f, false, false, -32f, -40.51f)
                lineTo(78.74f, 62.26f)
                lineToRelative(37.78f, -37.77f)
                lineToRelative(99f, 99f)
                close()
                moveTo(124f, 102f)
                arcToRelative(14f, 14f, 0f, true, true, -9.9f, 4.1f)
                arcTo(13.92f, 13.92f, 0f, false, true, 124f, 102f)
                close()
            }
        }.build()
        return _PaintBucket!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket: ImageVector? = null
