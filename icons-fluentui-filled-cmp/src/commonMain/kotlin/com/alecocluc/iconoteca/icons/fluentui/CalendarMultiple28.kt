package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarMultiple28: ImageVector
    get() {
        if (_CalendarMultiple28 != null) {
            return _CalendarMultiple28!!
        }
        _CalendarMultiple28 = ImageVector.Builder(
            name = "CalendarMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 24f)
                curveToRelative(0.59f, 0.9f, 1.6f, 1.5f, 2.75f, 1.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineToRelative(14.24f)
                arcTo(3.75f, 3.75f, 0f, false, true, 20.25f, 24f)
                horizontalLineTo(6f)
                close()
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(13.5f)
                curveTo(21.55f, 3f, 23f, 4.46f, 23f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(3f, 8.5f)
                verticalLineToRelative(11.25f)
                curveTo(3f, 21.55f, 4.46f, 23f, 6.25f, 23f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(8.5f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _CalendarMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMultiple28: ImageVector? = null
