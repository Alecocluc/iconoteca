package com.alecocluc.iconoteca.icons.radix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Radix.Square: ImageVector
    get() {
        if (_Square != null) {
            return _Square!!
        }
        _Square = ImageVector.Builder(
            name = "Square",
            defaultWidth = 15.dp,
            defaultHeight = 15.dp,
            viewportWidth = 15f,
            viewportHeight = 15f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14f)
                horizontalLineTo(1f)
                verticalLineTo(1f)
                horizontalLineTo(14f)
                verticalLineTo(14f)
                close()
                moveTo(2f, 13f)
                horizontalLineTo(13f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                verticalLineTo(13f)
                close()
            }
        }.build()
        return _Square!!
    }

@Suppress("ObjectPropertyName")
private var _Square: ImageVector? = null
