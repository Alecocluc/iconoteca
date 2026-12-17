package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Battery2Bar: ImageVector
    get() {
        if (_Battery2Bar != null) {
            return _Battery2Bar!!
        }
        _Battery2Bar = ImageVector.Builder(
            name = "Battery2Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4f)
                verticalLineToRelative(18f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-2f, 2f)
                horizontalLineTo(9f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Battery2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Battery2Bar: ImageVector? = null
