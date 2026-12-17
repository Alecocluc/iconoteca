package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CalendarDataBar32: ImageVector
    get() {
        if (_CalendarDataBar32 != null) {
            return _CalendarDataBar32!!
        }
        _CalendarDataBar32 = ImageVector.Builder(
            name = "CalendarDataBar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 11f)
                verticalLineToRelative(13.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(11f)
                curveToRelative(-0.35f, 0f, -0.68f, 0.05f, -1f, 0.14f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                close()
                moveToRelative(3.5f, -7f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(24f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(24f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(5f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(-12f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _CalendarDataBar32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarDataBar32: ImageVector? = null
