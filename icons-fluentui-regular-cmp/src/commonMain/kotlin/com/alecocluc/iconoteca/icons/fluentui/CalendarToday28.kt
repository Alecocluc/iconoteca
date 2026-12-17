package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarToday28: ImageVector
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
                moveTo(25f, 6.25f)
                curveTo(25f, 4.45f, 23.54f, 3f, 21.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(15.5f)
                curveTo(3f, 23.55f, 4.46f, 25f, 6.25f, 25f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(19f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6f)
                verticalLineTo(25f)
                horizontalLineToRelative(6f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                close()
                moveTo(6.25f, 4.5f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(-19f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(9f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(0.5f, 7.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1f, -1.12f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1f, 1.12f)
                lineToRelative(1f, -0.89f)
                verticalLineToRelative(5.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5.83f)
                lineToRelative(1f, 0.89f)
                close()
            }
        }.build()
        return _CalendarToday28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday28: ImageVector? = null
