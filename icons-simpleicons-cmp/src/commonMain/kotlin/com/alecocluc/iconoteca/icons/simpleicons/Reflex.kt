package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Reflex: ImageVector
    get() {
        if (_Reflex != null) {
            return _Reflex!!
        }
        _Reflex = ImageVector.Builder(
            name = "Reflex",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 15f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-9f)
                close()
                moveTo(2f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-5f)
                horizontalLineTo(7f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Reflex!!
    }

@Suppress("ObjectPropertyName")
private var _Reflex: ImageVector? = null
