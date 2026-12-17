package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CalendarViewDay: ImageVector
    get() {
        if (_CalendarViewDay != null) {
            return _CalendarViewDay!!
        }
        _CalendarViewDay = ImageVector.Builder(
            name = "CalendarViewDay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(16f, -5f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(14f)
                moveToRelative(2f, -2f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-5f)
                close()
                moveTo(3f, 6f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 12f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _CalendarViewDay!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarViewDay: ImageVector? = null
