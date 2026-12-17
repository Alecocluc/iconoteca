package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarRtl12: ImageVector
    get() {
        if (_CalendarRtl12 != null) {
            return _CalendarRtl12!!
        }
        _CalendarRtl12 = ImageVector.Builder(
            name = "CalendarRtl12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.95f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                horizontalLineToRelative(9.9f)
                close()
                moveTo(11f, 4f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8.5f, 11f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 8.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(10f)
                close()
                moveTo(9f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(6.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(7f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _CalendarRtl12!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarRtl12: ImageVector? = null
