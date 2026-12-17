package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarMultiple24: ImageVector
    get() {
        if (_CalendarMultiple24 != null) {
            return _CalendarMultiple24!!
        }
        _CalendarMultiple24 = ImageVector.Builder(
            name = "CalendarMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 5f)
                verticalLineToRelative(11.35f)
                arcTo(3.65f, 3.65f, 0f, false, true, 16.35f, 20f)
                horizontalLineTo(5.01f)
                curveToRelative(0.57f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(8.6f)
                curveToRelative(2.84f, 0f, 5.15f, -2.3f, 5.15f, -5.15f)
                verticalLineToRelative(-8.6f)
                curveToRelative(0f, -1.15f, -0.6f, -2.17f, -1.5f, -2.74f)
                close()
                moveTo(5.24f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(10.5f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(19f, 3.45f, 17.54f, 2f, 15.75f, 2f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 7.5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(1.75f, -4f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(-14f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
            }
        }.build()
        return _CalendarMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMultiple24: ImageVector? = null
