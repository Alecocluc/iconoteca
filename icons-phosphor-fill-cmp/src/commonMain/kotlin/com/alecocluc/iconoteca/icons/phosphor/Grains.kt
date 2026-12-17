package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Grains: ImageVector
    get() {
        if (_Grains != null) {
            return _Grains!!
        }
        _Grains = ImageVector.Builder(
            name = "Grains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 56f)
                arcToRelative(87.52f, 87.52f, 0f, false, false, -31.84f, 6f)
                curveToRelative(-14.32f, -29.7f, -43.25f, -44.46f, -44.57f, -45.13f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                curveTo(123.1f, 17.51f, 94.17f, 32.27f, 79.85f, 62f)
                arcTo(87.52f, 87.52f, 0f, false, false, 48f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(88.12f, 88.12f, 0f, false, false, 75.48f, 87.1f)
                arcToRelative(4f, 4f, 0f, false, false, 4.52f, -4f)
                verticalLineTo(176.27f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, 7.47f, -8.25f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                verticalLineToRelative(51.14f)
                arcToRelative(4f, 4f, 0f, false, false, 4.52f, 4f)
                arcTo(88.12f, 88.12f, 0f, false, false, 216f, 144f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 208f, 56f)
                close()
                moveToRelative(-88f, 93.46f)
                arcToRelative(88f, 88f, 0f, false, false, -64f, -37.09f)
                verticalLineTo(72.44f)
                arcTo(72.1f, 72.1f, 0f, false, true, 120f, 144f)
                close()
                moveToRelative(8f, -42.1f)
                arcTo(88.61f, 88.61f, 0f, false, false, 94.16f, 69.11f)
                curveToRelative(9.21f, -19.21f, 26.4f, -31.33f, 33.84f, -35.9f)
                curveToRelative(7.45f, 4.58f, 24.63f, 16.7f, 33.84f, 35.9f)
                arcTo(88.61f, 88.61f, 0f, false, false, 128f, 107.36f)
                close()
                moveToRelative(72f, 5f)
                arcToRelative(88f, 88f, 0f, false, false, -64f, 37.09f)
                verticalLineTo(144f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, 64f, -71.56f)
                close()
            }
        }.build()
        return _Grains!!
    }

@Suppress("ObjectPropertyName")
private var _Grains: ImageVector? = null
