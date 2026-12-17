package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarChat20: ImageVector
    get() {
        if (_CalendarChat20 != null) {
            return _CalendarChat20!!
        }
        _CalendarChat20 = ImageVector.Builder(
            name = "CalendarChat20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 16f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.08f, 0.27f, 0.18f, 0.52f, 0.29f, 0.77f)
                lineToRelative(-0.07f, 0.23f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(4.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(0f, -12f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(5.06f, 12.68f)
                lineToRelative(-0.54f, 1.8f)
                curveToRelative(-0.1f, 0.3f, 0.2f, 0.6f, 0.5f, 0.5f)
                lineToRelative(1.8f, -0.54f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -1.76f, -1.75f)
                close()
                moveTo(12.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _CalendarChat20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat20: ImageVector? = null
