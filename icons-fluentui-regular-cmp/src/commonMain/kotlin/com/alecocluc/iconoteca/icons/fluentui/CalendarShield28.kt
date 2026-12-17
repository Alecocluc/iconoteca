package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarShield28: ImageVector
    get() {
        if (_CalendarShield28 != null) {
            return _CalendarShield28!!
        }
        _CalendarShield28 = ImageVector.Builder(
            name = "CalendarShield28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineToRelative(8.9f)
                curveToRelative(-0.5f, -0.22f, -1f, -0.57f, -1.48f, -1.06f)
                lineToRelative(-0.02f, -0.02f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.83f)
                curveToRelative(0.2f, 0.53f, 0.43f, 1.03f, 0.73f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(1.75f, 13.02f)
                arcToRelative(5.62f, 5.62f, 0f, false, false, 3.1f, 0.98f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveToRelative(-3.2f, -1.06f, -4.84f, -3.25f, -4.84f, -6.47f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                curveToRelative(0.34f, 0.34f, 0.7f, 0.63f, 1.05f, 0.87f)
                close()
                moveTo(21.75f, 4.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(19f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _CalendarShield28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield28: ImageVector? = null
