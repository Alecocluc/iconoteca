package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Crop: ImageVector
    get() {
        if (_Crop != null) {
            return _Crop!!
        }
        _Crop = ImageVector.Builder(
            name = "Crop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 64f)
                verticalLineTo(192f)
                horizontalLineTo(64f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(200f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(200f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(232f)
                arcTo(8f, 8f, 0f, false, true, 240f, 192f)
                close()
                moveTo(96f, 72f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
        }.build()
        return _Crop!!
    }

@Suppress("ObjectPropertyName")
private var _Crop: ImageVector? = null
