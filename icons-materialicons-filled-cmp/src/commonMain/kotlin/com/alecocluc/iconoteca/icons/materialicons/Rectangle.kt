package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Rectangle: ImageVector
    get() {
        if (_Rectangle != null) {
            return _Rectangle!!
        }
        _Rectangle = ImageVector.Builder(
            name = "Rectangle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(16f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _Rectangle!!
    }

@Suppress("ObjectPropertyName")
private var _Rectangle: ImageVector? = null
