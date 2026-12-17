package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CalendarViewWeek: ImageVector
    get() {
        if (_CalendarViewWeek != null) {
            return _CalendarViewWeek!!
        }
        _CalendarViewWeek = ImageVector.Builder(
            name = "CalendarViewWeek",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                close()
                moveToRelative(-9f, 2f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(12f)
                horizontalLineTo(13f)
                verticalLineTo(6f)
                close()
                moveToRelative(-2f, 12f)
                horizontalLineTo(8.5f)
                verticalLineTo(6f)
                horizontalLineTo(11f)
                verticalLineToRelative(12f)
                close()
                moveTo(4f, 6f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
                moveToRelative(16f, 12f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(6f)
                horizontalLineTo(20f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _CalendarViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewWeek: ImageVector? = null
