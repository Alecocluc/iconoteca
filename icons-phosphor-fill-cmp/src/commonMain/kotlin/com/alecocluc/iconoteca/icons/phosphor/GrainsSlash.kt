package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GrainsSlash: ImageVector
    get() {
        if (_GrainsSlash != null) {
            return _GrainsSlash!!
        }
        _GrainsSlash = ImageVector.Builder(
            name = "GrainsSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineToRelative(9.73f, 10.71f)
                quadTo(49.91f, 56f, 48f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(88f, 88f, 0f, false, false, 149.21f, 63.22f)
                lineToRelative(12.87f, 14.16f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(128f, 163.37f)
                arcToRelative(88.16f, 88.16f, 0f, false, false, -72f, -51f)
                verticalLineTo(72.44f)
                arcToRelative(71.31f, 71.31f, 0f, false, true, 13.18f, 2.75f)
                lineTo(136.29f, 149f)
                arcTo(88.17f, 88.17f, 0f, false, false, 128f, 163.37f)
                close()
                moveTo(216f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(88.13f, 88.13f, 0f, false, true, -3.15f, 23.4f)
                arcToRelative(8f, 8f, 0f, false, true, -5.85f, 5.66f)
                arcToRelative(7.88f, 7.88f, 0f, false, true, -1.86f, 0.22f)
                arcToRelative(8f, 8f, 0f, false, true, -5.92f, -2.62f)
                lineTo(165.9f, 134f)
                arcToRelative(8f, 8f, 0f, false, true, 2.3f, -12.51f)
                arcToRelative(86.64f, 86.64f, 0f, false, true, 31.8f, -9.14f)
                verticalLineTo(72.45f)
                arcToRelative(72.33f, 72.33f, 0f, false, false, -50.35f, 29.36f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.39f)
                arcToRelative(88.15f, 88.15f, 0f, false, true, 25.16f, -23.3f)
                curveTo(152.62f, 49.8f, 135.45f, 37.74f, 128f, 33.2f)
                arcToRelative(99.79f, 99.79f, 0f, false, false, -23.4f, 19.94f)
                arcTo(8f, 8f, 0f, false, true, 92.39f, 42.81f)
                arcToRelative(112.32f, 112.32f, 0f, false, true, 32f, -26f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                curveToRelative(1.32f, 0.66f, 30.27f, 15.43f, 44.59f, 45.15f)
                arcTo(87.91f, 87.91f, 0f, false, true, 208f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 64f)
                close()
            }
        }.build()
        return _GrainsSlash!!
    }

@Suppress("ObjectPropertyName")
private var _GrainsSlash: ImageVector? = null
