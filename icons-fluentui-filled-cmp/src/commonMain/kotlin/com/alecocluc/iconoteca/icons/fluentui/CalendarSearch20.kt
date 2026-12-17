package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarSearch20: ImageVector
    get() {
        if (_CalendarSearch20 != null) {
            return _CalendarSearch20!!
        }
        _CalendarSearch20 = ImageVector.Builder(
            name = "CalendarSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 14.5f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.47f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.06f, 5.97f)
                lineTo(10.62f, 17f)
                horizontalLineToRelative(3.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
                moveToRelative(0f, -9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(7.1f, 16.3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(7.1f, 16.3f)
                close()
                moveToRelative(0.4f, -2.8f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _CalendarSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarSearch20: ImageVector? = null
