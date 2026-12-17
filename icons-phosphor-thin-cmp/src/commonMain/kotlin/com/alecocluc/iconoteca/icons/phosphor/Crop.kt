package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Crop: ImageVector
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
            ) {
                moveTo(236f, 192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(196f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(196f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(68f)
                horizontalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(60f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(232f)
                arcTo(4f, 4f, 0f, false, true, 236f, 192f)
                close()
                moveTo(96f, 68f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
            }
        }.build()
        return _Crop!!
    }

@Suppress("ObjectPropertyName")
private var _Crop: ImageVector? = null
