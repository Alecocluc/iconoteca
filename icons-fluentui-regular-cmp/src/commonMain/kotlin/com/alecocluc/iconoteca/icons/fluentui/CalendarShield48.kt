package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarShield48: ImageVector
    get() {
        if (_CalendarShield48 != null) {
            return _CalendarShield48!!
        }
        _CalendarShield48 = ImageVector.Builder(
            name = "CalendarShield48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(14.16f)
                curveToRelative(-0.82f, -0.3f, -1.66f, -0.71f, -2.5f, -1.26f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(-31f)
                verticalLineToRelative(19.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(14.54f)
                curveToRelative(0.32f, 0.88f, 0.76f, 1.71f, 1.3f, 2.5f)
                horizontalLineTo(12.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(33.5f, 15.22f)
                curveToRelative(0.83f, 0.45f, 1.66f, 0.8f, 2.5f, 1.05f)
                curveToRelative(1.07f, 0.32f, 2.16f, 0.48f, 3.25f, 0.48f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(35f)
                curveToRelative(0f, 5f, -2.96f, 8.68f, -8.73f, 10.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0f)
                arcToRelative(15.93f, 15.93f, 0f, false, true, -6.1f, -3.95f)
                arcTo(10.11f, 10.11f, 0f, false, true, 28f, 35f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                curveToRelative(2.66f, 0f, 5.26f, -0.94f, 7.8f, -2.85f)
                curveToRelative(0.27f, -0.2f, 0.63f, -0.2f, 0.9f, 0f)
                curveToRelative(0.68f, 0.51f, 1.36f, 0.95f, 2.05f, 1.32f)
                close()
                moveTo(12.25f, 8.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(31f)
                verticalLineToRelative(-1.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _CalendarShield48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield48: ImageVector? = null
