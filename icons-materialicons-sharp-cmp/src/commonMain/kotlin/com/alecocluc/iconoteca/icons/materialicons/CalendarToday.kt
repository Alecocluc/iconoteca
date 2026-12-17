package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CalendarToday: ImageVector
    get() {
        if (_CalendarToday != null) {
            return _CalendarToday!!
        }
        _CalendarToday = ImageVector.Builder(
            name = "CalendarToday",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3f)
                horizontalLineToRelative(-3f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineTo(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(13f)
                close()
            }
        }.build()
        return _CalendarToday!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday: ImageVector? = null
