package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarShield16: ImageVector
    get() {
        if (_CalendarShield16 != null) {
            return _CalendarShield16!!
        }
        _CalendarShield16 = ImageVector.Builder(
            name = "CalendarShield16",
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
                verticalLineToRelative(3f)
                arcToRelative(4.31f, 4.31f, 0f, false, true, -1f, -0.65f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2.7f)
                curveToRelative(0.09f, 0.36f, 0.22f, 0.7f, 0.38f, 1f)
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
                moveToRelative(0.38f, 4.16f)
                curveToRelative(0.5f, 0.53f, 1.48f, 1.38f, 2.68f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, 0.48f)
                verticalLineToRelative(2.33f)
                curveToRelative(0f, 3.12f, -2.78f, 4.25f, -3.39f, 4.46f)
                arcToRelative(0.34f, 0.34f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.2f, -3.39f, -1.34f, -3.39f, -4.46f)
                verticalLineTo(9.19f)
                curveToRelative(0f, -0.24f, 0.2f, -0.44f, 0.44f, -0.48f)
                arcToRelative(4.95f, 4.95f, 0f, false, false, 2.68f, -1.55f)
                curveToRelative(0.2f, -0.21f, 0.56f, -0.21f, 0.76f, 0f)
                close()
            }
        }.build()
        return _CalendarShield16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield16: ImageVector? = null
