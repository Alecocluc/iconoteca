package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GrainsSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 64f)
                verticalLineToRelative(56f)
                arcToRelative(80f, 80f, 0f, false, false, -80f, 80f)
                arcToRelative(80f, 80f, 0f, false, false, -80f, -80f)
                verticalLineTo(64f)
                arcToRelative(79.67f, 79.67f, 0f, false, true, 36.05f, 8.59f)
                verticalLineToRelative(0f)
                curveTo(95.62f, 40.19f, 128f, 24f, 128f, 24f)
                reflectiveCurveTo(160.39f, 40.19f, 172f, 72.58f)
                horizontalLineToRelative(0f)
                arcTo(79.6f, 79.6f, 0f, false, true, 208f, 64f)
                close()
            }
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
                moveTo(120f, 215.56f)
                arcTo(72.1f, 72.1f, 0f, false, true, 56f, 144f)
                verticalLineTo(128.44f)
                arcTo(72.1f, 72.1f, 0f, false, true, 120f, 200f)
                close()
                moveTo(56f, 112.37f)
                verticalLineTo(72.44f)
                arcToRelative(71.31f, 71.31f, 0f, false, true, 13.18f, 2.75f)
                lineTo(136.29f, 149f)
                arcTo(88.17f, 88.17f, 0f, false, false, 128f, 163.37f)
                arcTo(88.16f, 88.16f, 0f, false, false, 56f, 112.37f)
                close()
                moveToRelative(80f, 103.19f)
                verticalLineTo(200f)
                arcToRelative(72.09f, 72.09f, 0f, false, true, 11.36f, -38.81f)
                lineToRelative(31.08f, 34.19f)
                arcTo(71.85f, 71.85f, 0f, false, true, 136f, 215.56f)
                close()
                moveTo(216f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(88.13f, 88.13f, 0f, false, true, -3.15f, 23.4f)
                arcToRelative(8f, 8f, 0f, false, true, -7.71f, 5.88f)
                arcTo(7.79f, 7.79f, 0f, false, true, 203f, 173f)
                arcToRelative(8f, 8f, 0f, false, true, -5.59f, -9.83f)
                arcTo(72.55f, 72.55f, 0f, false, false, 200f, 144f)
                verticalLineTo(128.43f)
                arcToRelative(71.07f, 71.07f, 0f, false, false, -24.56f, 7.33f)
                arcToRelative(8f, 8f, 0f, true, true, -7.24f, -14.26f)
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
