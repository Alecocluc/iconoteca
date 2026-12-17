package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CloseFullscreen: ImageVector
    get() {
        if (_CloseFullscreen != null) {
            return _CloseFullscreen!!
        }
        _CloseFullscreen = ImageVector.Builder(
            name = "CloseFullscreen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3.41f)
                lineTo(16.71f, 8.7f)
                lineTo(20f, 12f)
                horizontalLineToRelative(-8f)
                verticalLineTo(4f)
                lineToRelative(3.29f, 3.29f)
                lineTo(20.59f, 2f)
                lineTo(22f, 3.41f)
                close()
                moveTo(3.41f, 22f)
                lineToRelative(5.29f, -5.29f)
                lineTo(12f, 20f)
                verticalLineToRelative(-8f)
                horizontalLineTo(4f)
                lineToRelative(3.29f, 3.29f)
                lineTo(2f, 20.59f)
                lineTo(3.41f, 22f)
                close()
            }
        }.build()
        return _CloseFullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _CloseFullscreen: ImageVector? = null
