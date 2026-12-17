package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Omarchy: ImageVector
    get() {
        if (_Omarchy != null) {
            return _Omarchy!!
        }
        _Omarchy = ImageVector.Builder(
            name = "Omarchy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(12.8f)
                verticalLineToRelative(-3.2f)
                horizontalLineToRelative(8f)
                verticalLineTo(3.2f)
                horizontalLineToRelative(-3.2f)
                verticalLineToRelative(1.6f)
                horizontalLineToRelative(1.6f)
                verticalLineToRelative(14.4f)
                horizontalLineTo(4.8f)
                verticalLineTo(4.8f)
                horizontalLineToRelative(8f)
                verticalLineTo(1.6f)
                horizontalLineToRelative(9.6f)
                verticalLineToRelative(20.8f)
                horizontalLineToRelative(-8f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(1.6f, 1.6f)
                horizontalLineToRelative(9.6f)
                verticalLineToRelative(1.6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(8f)
                horizontalLineTo(1.6f)
                close()
                moveToRelative(0f, 11.2f)
                horizontalLineToRelative(1.6f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.6f)
                horizontalLineTo(1.6f)
                close()
            }
        }.build()
        return _Omarchy!!
    }

@Suppress("ObjectPropertyName")
private var _Omarchy: ImageVector? = null
