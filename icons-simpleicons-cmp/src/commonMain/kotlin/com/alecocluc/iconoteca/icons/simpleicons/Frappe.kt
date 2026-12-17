package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Frappe: ImageVector
    get() {
        if (_Frappe != null) {
            return _Frappe!!
        }
        _Frappe = ImageVector.Builder(
            name = "Frappe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.88f, 0f)
                curveTo(1.29f, 0f, 0f, 1.29f, 0f, 2.88f)
                verticalLineToRelative(18.24f)
                curveTo(0f, 22.71f, 1.29f, 24f, 2.88f, 24f)
                horizontalLineToRelative(18.24f)
                curveToRelative(1.59f, 0f, 2.88f, -1.29f, 2.88f, -2.88f)
                verticalLineTo(2.88f)
                curveTo(24f, 1.29f, 22.71f, 0f, 21.12f, 0f)
                horizontalLineTo(2.88f)
                close()
                moveTo(8.4f, 6f)
                horizontalLineToRelative(8.024f)
                verticalLineToRelative(2.111f)
                horizontalLineTo(8.4f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 5.385f)
                horizontalLineToRelative(7.49f)
                verticalLineToRelative(2.113f)
                horizontalLineToRelative(-4.93f)
                verticalLineTo(18f)
                horizontalLineTo(8.4f)
                verticalLineToRelative(-6.615f)
                close()
            }
        }.build()
        return _Frappe!!
    }

@Suppress("ObjectPropertyName")
private var _Frappe: ImageVector? = null
