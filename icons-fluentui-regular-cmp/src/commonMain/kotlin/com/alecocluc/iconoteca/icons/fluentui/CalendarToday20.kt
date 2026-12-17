package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarToday20: ImageVector
    get() {
        if (_CalendarToday20 != null) {
            return _CalendarToday20!!
        }
        _CalendarToday20 = ImageVector.Builder(
            name = "CalendarToday20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(11f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(0.88f, 5.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.06f)
                lineToRelative(-0.68f, -0.56f)
                verticalLineToRelative(3.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3.93f)
                lineToRelative(-0.68f, 0.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.64f, -0.76f)
                lineToRelative(1.5f, -1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, 0f)
                lineToRelative(1.5f, 1.25f)
                curveToRelative(0.21f, 0.17f, 0.24f, 0.49f, 0.06f, 0.7f)
                close()
            }
        }.build()
        return _CalendarToday20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday20: ImageVector? = null
