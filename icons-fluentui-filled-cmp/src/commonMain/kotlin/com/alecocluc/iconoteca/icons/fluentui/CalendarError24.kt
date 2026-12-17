package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarError24: ImageVector
    get() {
        if (_CalendarError24 != null) {
            return _CalendarError24!!
        }
        _CalendarError24 = ImageVector.Builder(
            name = "CalendarError24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 12.02f)
                verticalLineTo(8.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(9.25f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(5.77f)
                arcTo(6.5f, 6.5f, 0f, false, true, 21f, 12.02f)
                close()
                moveToRelative(0f, -5.77f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(2f, 11.25f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-6f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(1.13f, 6f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 1.25f, 0f)
                close()
            }
        }.build()
        return _CalendarError24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarError24: ImageVector? = null
