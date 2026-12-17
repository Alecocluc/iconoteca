package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Seat20: ImageVector
    get() {
        if (_Seat20 != null) {
            return _Seat20!!
        }
        _Seat20 = ImageVector.Builder(
            name = "Seat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.76f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -4.5f, 0.58f)
                arcToRelative(3f, 3f, 0f, false, false, -5f, 0f)
                arcTo(3f, 3f, 0f, false, false, 3f, 9.76f)
                verticalLineTo(6f)
                close()
                moveToRelative(9f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(1f, 5f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-6f, 0f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Seat20!!
    }

@Suppress("ObjectPropertyName")
private var _Seat20: ImageVector? = null
