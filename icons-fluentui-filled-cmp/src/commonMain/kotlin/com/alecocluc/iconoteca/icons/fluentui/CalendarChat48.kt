package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarChat48: ImageVector
    get() {
        if (_CalendarChat48 != null) {
            return _CalendarChat48!!
        }
        _CalendarChat48 = ImageVector.Builder(
            name = "CalendarChat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35f, 24f)
                arcToRelative(11f, 11f, 0f, true, true, -5.26f, 20.66f)
                lineToRelative(-4.52f, 1.3f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -1.18f, -1.18f)
                lineToRelative(1.3f, -4.52f)
                arcTo(11f, 11f, 0f, false, true, 35f, 24f)
                close()
                moveToRelative(7f, 0.04f)
                arcToRelative(13f, 13f, 0f, false, false, -18.8f, 16.42f)
                lineTo(22.76f, 42f)
                horizontalLineTo(12.25f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(7.54f)
                close()
                moveTo(31f, 36f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, -4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(4.75f, -26f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
            }
        }.build()
        return _CalendarChat48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat48: ImageVector? = null
