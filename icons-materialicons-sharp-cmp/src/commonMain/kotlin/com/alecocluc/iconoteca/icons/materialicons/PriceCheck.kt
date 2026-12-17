package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PriceCheck: ImageVector
    get() {
        if (_PriceCheck != null) {
            return _PriceCheck!!
        }
        _PriceCheck = ImageVector.Builder(
            name = "PriceCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4f)
                horizontalLineTo(8.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(11f)
                close()
                moveToRelative(8.59f, 4.52f)
                lineToRelative(-5.66f, 5.65f)
                lineToRelative(-2.83f, -2.83f)
                lineToRelative(-1.41f, 1.42f)
                lineTo(13.93f, 21f)
                lineTo(21f, 13.93f)
                close()
            }
        }.build()
        return _PriceCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PriceCheck: ImageVector? = null
