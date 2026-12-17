package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CalendarPattern32: ImageVector
    get() {
        if (_CalendarPattern32 != null) {
            return _CalendarPattern32!!
        }
        _CalendarPattern32 = ImageVector.Builder(
            name = "CalendarPattern32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 24.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                close()
                moveTo(24.5f, 4f)
                horizontalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(24f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                close()
                moveTo(4f, 16.3f)
                lineTo(9.3f, 11f)
                horizontalLineTo(4f)
                verticalLineToRelative(5.3f)
                close()
                moveToRelative(0f, 1.4f)
                verticalLineTo(20f)
                horizontalLineToRelative(3.3f)
                lineToRelative(9f, -9f)
                horizontalLineToRelative(-5.6f)
                lineTo(4f, 17.7f)
                close()
                moveTo(17.7f, 11f)
                lineToRelative(-9f, 9f)
                horizontalLineToRelative(5.6f)
                lineToRelative(9f, -9f)
                horizontalLineToRelative(-5.6f)
                close()
                moveToRelative(7f, 0f)
                lineToRelative(-9f, 9f)
                horizontalLineToRelative(5.6f)
                lineToRelative(6.7f, -6.7f)
                verticalLineTo(11f)
                horizontalLineToRelative(-3.3f)
                close()
                moveToRelative(3.3f, 3.7f)
                lineTo(22.7f, 20f)
                horizontalLineTo(28f)
                verticalLineToRelative(-5.3f)
                close()
            }
        }.build()
        return _CalendarPattern32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPattern32: ImageVector? = null
