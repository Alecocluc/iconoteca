package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarLtr12: ImageVector
    get() {
        if (_CalendarLtr12 != null) {
            return _CalendarLtr12!!
        }
        _CalendarLtr12 = ImageVector.Builder(
            name = "CalendarLtr12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.05f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(1.2f, 0f, 2.22f, 0.86f, 2.45f, 2f)
                horizontalLineToRelative(-9.9f)
                close()
                moveTo(1f, 4f)
                verticalLineToRelative(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 11f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11f, 8.5f)
                verticalLineTo(4f)
                horizontalLineTo(1f)
                close()
                moveToRelative(2f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(7.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _CalendarLtr12!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarLtr12: ImageVector? = null
