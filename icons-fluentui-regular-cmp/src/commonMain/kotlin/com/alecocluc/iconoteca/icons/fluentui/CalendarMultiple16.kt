package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarMultiple16: ImageVector
    get() {
        if (_CalendarMultiple16 != null) {
            return _CalendarMultiple16!!
        }
        _CalendarMultiple16 = ImageVector.Builder(
            name = "CalendarMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 12f)
                horizontalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(3.09f, 4f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineTo(3.1f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 9.5f)
                verticalLineTo(5f)
                close()
                moveToRelative(3.5f, 9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(5.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(4.5f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3.25f)
                curveTo(14f, 12.1f, 12.1f, 14f, 9.75f, 14f)
                horizontalLineTo(6.5f)
                close()
            }
        }.build()
        return _CalendarMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMultiple16: ImageVector? = null
