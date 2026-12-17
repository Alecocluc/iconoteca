package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarTemplate32: ImageVector
    get() {
        if (_CalendarTemplate32 != null) {
            return _CalendarTemplate32!!
        }
        _CalendarTemplate32 = ImageVector.Builder(
            name = "CalendarTemplate32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 26f, 6.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.78f, 0f, -1.52f, 0.18f, -2.18f, 0.5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.17f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -0.67f, 2.5f)
                verticalLineTo(26f)
                horizontalLineToRelative(-5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 21.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(7f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(6f, 7.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(10f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineTo(18f)
                horizontalLineTo(13f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(0f, 10f)
                verticalLineTo(20f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-10f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, -3.5f)
                close()
            }
        }.build()
        return _CalendarTemplate32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarTemplate32: ImageVector? = null
