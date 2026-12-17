package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Crop: ImageVector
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
                moveTo(238f, 192f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(198f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(198f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(70f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(58f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(186f)
                horizontalLineTo(232f)
                arcTo(6f, 6f, 0f, false, true, 238f, 192f)
                close()
                moveTo(96f, 70f)
                horizontalLineToRelative(90f)
                verticalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
        }.build()
        return _Crop!!
    }

@Suppress("ObjectPropertyName")
private var _Crop: ImageVector? = null
