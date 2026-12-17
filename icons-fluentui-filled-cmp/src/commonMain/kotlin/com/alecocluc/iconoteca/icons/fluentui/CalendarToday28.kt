package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarToday28: ImageVector
    get() {
        if (_CalendarToday28 != null) {
            return _CalendarToday28!!
        }
        _CalendarToday28 = ImageVector.Builder(
            name = "CalendarToday28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(11f, 7.25f)
                verticalLineTo(9.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(12.25f)
                curveTo(3f, 23.55f, 4.46f, 25f, 6.25f, 25f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-3.57f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.66f, -2.99f)
                lineToRelative(2.25f, -2f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.32f, 0f)
                lineToRelative(2.25f, 2f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.66f, 2.99f)
                verticalLineTo(25f)
                horizontalLineToRelative(6f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                close()
                moveToRelative(-8.75f, -8.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveToRelative(8.75f, -7f)
                curveTo(25f, 4.45f, 23.54f, 3f, 21.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(22f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(-9.25f, 14.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -1.12f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, 1.12f)
                lineToRelative(1f, -0.89f)
                verticalLineToRelative(5.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.83f)
                lineToRelative(1f, 0.9f)
                close()
            }
        }.build()
        return _CalendarToday28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday28: ImageVector? = null
