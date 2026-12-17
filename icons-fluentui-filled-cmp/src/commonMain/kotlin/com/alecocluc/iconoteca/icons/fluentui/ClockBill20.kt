package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockBill20: ImageVector
    get() {
        if (_ClockBill20 != null) {
            return _ClockBill20!!
        }
        _ClockBill20 = ImageVector.Builder(
            name = "ClockBill20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(8f, 8f, 0f, true, true, -1f, 15.94f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(3f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
                moveToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.41f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(4.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.41f)
                close()
                moveTo(1f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _ClockBill20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockBill20: ImageVector? = null
