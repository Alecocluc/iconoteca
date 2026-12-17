package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Grains: ImageVector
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
                moveTo(208f, 56f)
                arcToRelative(87.53f, 87.53f, 0f, false, false, -31.85f, 6f)
                curveToRelative(-14.32f, -29.7f, -43.25f, -44.46f, -44.57f, -45.13f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                curveToRelative(-1.33f, 0.67f, -30.25f, 15.43f, -44.57f, 45.13f)
                arcTo(87.53f, 87.53f, 0f, false, false, 48f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 208f, 56f)
                close()
                moveTo(120f, 215.56f)
                arcTo(72.1f, 72.1f, 0f, false, true, 56f, 144f)
                verticalLineTo(128.44f)
                arcTo(72.1f, 72.1f, 0f, false, true, 120f, 200f)
                close()
                moveToRelative(0f, -66.1f)
                arcToRelative(88f, 88f, 0f, false, false, -64f, -37.09f)
                verticalLineTo(72.44f)
                arcTo(72.1f, 72.1f, 0f, false, true, 120f, 144f)
                close()
                moveTo(94.15f, 69.11f)
                curveTo(103.37f, 49.89f, 120.58f, 37.76f, 128f, 33.2f)
                curveToRelative(7.44f, 4.54f, 24.6f, 16.6f, 33.84f, 35.91f)
                arcTo(88.51f, 88.51f, 0f, false, false, 128f, 107.36f)
                arcTo(88.51f, 88.51f, 0f, false, false, 94.15f, 69.11f)
                close()
                moveTo(200f, 144f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, -64f, 71.56f)
                verticalLineTo(200f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, 64f, -71.56f)
                close()
                moveToRelative(0f, -31.63f)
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
