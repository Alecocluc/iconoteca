package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarVideo24: ImageVector
    get() {
        if (_CalendarVideo24 != null) {
            return _CalendarVideo24!!
        }
        _CalendarVideo24 = ImageVector.Builder(
            name = "CalendarVideo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.25f, 4.5f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(9f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                horizontalLineTo(1.25f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(0.75f)
                verticalLineTo(13.5f)
                curveToRelative(0f, -2.35f, 1.9f, -4.25f, 4.25f, -4.25f)
                horizontalLineToRelative(6f)
                curveToRelative(0.44f, 0f, 0.85f, 0.07f, 1.25f, 0.19f)
                verticalLineTo(6f)
                horizontalLineTo(1.25f)
                close()
                moveToRelative(14.25f, 4.25f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, 3.25f, 3.1f)
                lineToRelative(2.47f, -1.8f)
                arcTo(1.75f, 1.75f, 0f, false, true, 24f, 12.96f)
                verticalLineToRelative(7.08f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.78f, 1.41f)
                lineToRelative(-2.47f, -1.8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, 3.1f)
                horizontalLineToRelative(-6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _CalendarVideo24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarVideo24: ImageVector? = null
