package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarShield28: ImageVector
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
                moveTo(25f, 9.5f)
                verticalLineToRelative(5.66f)
                curveToRelative(-0.5f, -0.23f, -1f, -0.58f, -1.48f, -1.07f)
                arcToRelative(2f, 2f, 0f, false, false, -2.83f, 0f)
                curveToRelative(-1f, 1f, -2.02f, 1.41f, -3.09f, 1.41f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.68f, 0.39f, 3.2f, 1.21f, 4.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(22f)
                close()
                moveToRelative(-2.55f, 5.65f)
                curveToRelative(0.8f, 0.79f, 1.64f, 1.33f, 2.55f, 1.6f)
                curveToRelative(0.51f, 0.17f, 1.05f, 0.25f, 1.6f, 0.25f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 3.22f, -1.64f, 5.4f, -4.84f, 6.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0f)
                curveToRelative(-3.2f, -1.06f, -4.84f, -3.25f, -4.84f, -6.47f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(1.53f, 0f, 2.9f, -0.61f, 4.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                close()
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
            }
        }.build()
        return _CalendarShield28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield28: ImageVector? = null
