package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Spectrum: ImageVector
    get() {
        if (_Spectrum != null) {
            return _Spectrum!!
        }
        _Spectrum = ImageVector.Builder(
            name = "Spectrum",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 10.2f)
                arcTo(1.8f, 1.8f, 0f, false, false, 1.8f, 12f)
                horizontalLineToRelative(1.8f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, 8.4f, 8.4f)
                verticalLineToRelative(1.8f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 1.8f, 1.8f)
                horizontalLineToRelative(8.4f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 1.8f, -1.8f)
                verticalLineToRelative(-1.8f)
                curveTo(24f, 9.133f, 14.867f, 0f, 3.6f, 0f)
                horizontalLineTo(1.8f)
                arcTo(1.8f, 1.8f, 0f, false, false, 0f, 1.8f)
                verticalLineToRelative(8.4f)
                close()
            }
        }.build()
        return _Spectrum!!
    }

@Suppress("ObjectPropertyName")
private var _Spectrum: ImageVector? = null
