package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarMultiple28: ImageVector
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
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(3f, 21.55f, 4.46f, 23f, 6.25f, 23f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(23f, 4.45f, 21.54f, 3f, 19.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-17f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(0f, 2.25f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(11.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(4.25f, 17f)
                curveTo(7.6f, 25.5f, 6.59f, 24.9f, 6f, 24f)
                horizontalLineToRelative(14.24f)
                arcTo(3.75f, 3.75f, 0f, false, false, 24f, 20.25f)
                verticalLineTo(6.01f)
                curveToRelative(0.9f, 0.58f, 1.5f, 1.6f, 1.5f, 2.74f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 2.9f, -2.35f, 5.25f, -5.25f, 5.25f)
                horizontalLineTo(8.75f)
                close()
            }
        }.build()
        return _CalendarMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMultiple28: ImageVector? = null
