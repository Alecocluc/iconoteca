package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarToday16: ImageVector
    get() {
        if (_CalendarToday16 != null) {
            return _CalendarToday16!!
        }
        _CalendarToday16 = ImageVector.Builder(
            name = "CalendarToday16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                close()
                moveToRelative(3.78f, 11.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.22f, -0.41f)
                verticalLineToRelative(-3.43f)
                lineToRelative(0.68f, 0.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, -0.76f)
                lineToRelative(-1.5f, -1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0f)
                lineToRelative(-1.5f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.64f, 0.76f)
                lineToRelative(0.68f, -0.56f)
                verticalLineToRelative(3.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                curveToRelative(0.1f, 0f, 0.2f, -0.03f, 0.28f, -0.09f)
                close()
                moveToRelative(0.47f, -7.16f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _CalendarToday16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday16: ImageVector? = null
