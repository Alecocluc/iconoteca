package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Seat20: ImageVector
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
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10f, 6.5f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, -3.62f, 0.67f)
                arcToRelative(3f, 3f, 0f, false, false, -4.76f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 9.5f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.5f)
                close()
                moveTo(12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                close()
                moveToRelative(1f, 4f)
                verticalLineToRelative(-4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-9f, -1f)
                verticalLineToRelative(-3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineTo(16f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _Seat20!!
    }

@Suppress("ObjectPropertyName")
private var _Seat20: ImageVector? = null
