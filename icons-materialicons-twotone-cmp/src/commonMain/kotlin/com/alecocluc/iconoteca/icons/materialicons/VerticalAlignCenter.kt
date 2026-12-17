package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.VerticalAlignCenter: ImageVector
    get() {
        if (_VerticalAlignCenter != null) {
            return _VerticalAlignCenter!!
        }
        _VerticalAlignCenter = ImageVector.Builder(
            name = "VerticalAlignCenter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(1f)
                close()
                moveTo(4f, 11f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4f, 8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3f)
                lineToRelative(-4f, -4f)
                close()
            }
        }.build()
        return _VerticalAlignCenter!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignCenter: ImageVector? = null
