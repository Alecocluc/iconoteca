package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarShield48: ImageVector
    get() {
        if (_CalendarShield48 != null) {
            return _CalendarShield48!!
        }
        _CalendarShield48 = ImageVector.Builder(
            name = "CalendarShield48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                close()
                moveToRelative(0f, 4.25f)
                verticalLineToRelative(19.25f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(15.84f)
                arcTo(12.17f, 12.17f, 0f, false, true, 26f, 35f)
                verticalLineToRelative(-5.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 28.75f, 27f)
                curveToRelative(2.15f, 0f, 4.34f, -0.75f, 6.6f, -2.45f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 3.3f, 0f)
                curveToRelative(1.13f, 0.85f, 2.25f, 1.46f, 3.35f, 1.86f)
                verticalLineTo(16.5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(36f, 12.02f)
                arcToRelative(14.53f, 14.53f, 0f, false, true, -4.55f, -2.37f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.9f, 0f)
                curveToRelative(-2.54f, 1.9f, -5.14f, 2.85f, -7.8f, 2.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(35f)
                curveToRelative(0f, 2.73f, 0.88f, 5.07f, 2.63f, 7f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 6.1f, 3.95f)
                curveToRelative(0.17f, 0.07f, 0.37f, 0.07f, 0.54f, 0f)
                curveTo(43.04f, 43.68f, 46f, 40f, 46f, 35f)
                verticalLineToRelative(-5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                curveToRelative(-1.1f, 0f, -2.18f, -0.16f, -3.25f, -0.48f)
                close()
            }
        }.build()
        return _CalendarShield48!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield48: ImageVector? = null
