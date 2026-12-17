package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Micropython: ImageVector
    get() {
        if (_Micropython != null) {
            return _Micropython!!
        }
        _Micropython = ImageVector.Builder(
            name = "Micropython",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                horizontalLineToRelative(11.509f)
                verticalLineToRelative(18.737f)
                horizontalLineToRelative(0.982f)
                verticalLineTo(0f)
                horizontalLineTo(24f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(-5.263f)
                verticalLineTo(5.263f)
                horizontalLineToRelative(-0.983f)
                verticalLineTo(24f)
                horizontalLineTo(6.246f)
                verticalLineTo(5.263f)
                lineToRelative(-0.983f, 0.035f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                close()
                moveToRelative(22.246f, 19.509f)
                horizontalLineToRelative(-1.404f)
                verticalLineToRelative(2.386f)
                horizontalLineToRelative(1.404f)
                close()
            }
        }.build()
        return _Micropython!!
    }

@Suppress("ObjectPropertyName")
private var _Micropython: ImageVector? = null
