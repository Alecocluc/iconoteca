package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarStar16: ImageVector
    get() {
        if (_CalendarStar16 != null) {
            return _CalendarStar16!!
        }
        _CalendarStar16 = ImageVector.Builder(
            name = "CalendarStar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(2.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(4.5f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.02f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-0.47f, 1.53f)
                horizontalLineTo(9f)
                curveToRelative(-0.48f, 0f, -0.68f, 0.65f, -0.3f, 0.95f)
                lineToRelative(1.26f, 0.94f)
                lineToRelative(-0.48f, 1.53f)
                curveToRelative(-0.15f, 0.49f, 0.38f, 0.89f, 0.77f, 0.59f)
                lineToRelative(1.25f, -0.95f)
                lineToRelative(1.25f, 0.95f)
                curveToRelative(0.4f, 0.3f, 0.92f, -0.1f, 0.77f, -0.59f)
                lineToRelative(-0.48f, -1.53f)
                lineToRelative(1.25f, -0.94f)
                curveToRelative(0.4f, -0.3f, 0.2f, -0.95f, -0.3f, -0.95f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.47f, -1.53f)
                close()
            }
        }.build()
        return _CalendarStar16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarStar16: ImageVector? = null
