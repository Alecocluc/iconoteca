package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarPattern16: ImageVector
    get() {
        if (_CalendarPattern16 != null) {
            return _CalendarPattern16!!
        }
        _CalendarPattern16 = ImageVector.Builder(
            name = "CalendarPattern16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineTo(4.5f)
                close()
                moveTo(11.7f, 7f)
                horizontalLineTo(13f)
                verticalLineToRelative(0.3f)
                lineTo(10.3f, 10f)
                horizontalLineTo(8.7f)
                lineToRelative(3f, -3f)
                close()
                moveToRelative(-1.4f, 0f)
                lineToRelative(-3f, 3f)
                horizontalLineTo(5.7f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(1.6f)
                close()
                moveToRelative(-6f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.3f)
                lineTo(5.7f, 7f)
                horizontalLineToRelative(1.6f)
                lineToRelative(-3f, 3f)
                close()
                moveTo(3f, 8.3f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.3f)
                lineTo(3f, 8.3f)
                close()
                moveToRelative(8.7f, 1.7f)
                lineTo(13f, 8.7f)
                verticalLineTo(10f)
                horizontalLineToRelative(-1.3f)
                close()
            }
        }.build()
        return _CalendarPattern16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPattern16: ImageVector? = null
