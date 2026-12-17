package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarPattern20: ImageVector
    get() {
        if (_CalendarPattern20 != null) {
            return _CalendarPattern20!!
        }
        _CalendarPattern20 = ImageVector.Builder(
            name = "CalendarPattern20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                close()
                moveTo(4f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                close()
                moveTo(14.7f, 8f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(2.6f)
                lineTo(16f, 9.3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1.3f)
                close()
                moveToRelative(-1.4f, 0f)
                horizontalLineToRelative(-2.6f)
                lineToRelative(-4f, 4f)
                horizontalLineToRelative(2.6f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(-8f, 4f)
                lineToRelative(4f, -4f)
                horizontalLineTo(6.7f)
                lineTo(4f, 10.7f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.3f)
                close()
                moveTo(4f, 9.3f)
                lineTo(5.3f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.3f)
                close()
                moveTo(14.7f, 12f)
                horizontalLineTo(16f)
                verticalLineToRelative(-1.3f)
                lineTo(14.7f, 12f)
                close()
            }
        }.build()
        return _CalendarPattern20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPattern20: ImageVector? = null
