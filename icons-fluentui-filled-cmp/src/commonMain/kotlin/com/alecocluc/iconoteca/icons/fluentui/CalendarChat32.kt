package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarChat32: ImageVector
    get() {
        if (_CalendarChat32 != null) {
            return _CalendarChat32!!
        }
        _CalendarChat32 = ImageVector.Builder(
            name = "CalendarChat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -3.5f, 14.13f)
                lineToRelative(-3.37f, 0.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.61f, -0.6f)
                lineToRelative(0.85f, -3.38f)
                arcTo(7.5f, 7.5f, 0f, false, true, 23f, 15.5f)
                close()
                moveToRelative(6f, 0.8f)
                arcToRelative(9f, 9f, 0f, false, false, -14.22f, 10.38f)
                lineTo(14.2f, 29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(5.3f)
                close()
                moveTo(20.25f, 24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
            }
        }.build()
        return _CalendarChat32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat32: ImageVector? = null
