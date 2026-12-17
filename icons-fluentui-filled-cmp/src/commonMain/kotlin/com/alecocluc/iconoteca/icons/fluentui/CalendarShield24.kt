package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarShield24: ImageVector
    get() {
        if (_CalendarShield24 != null) {
            return _CalendarShield24!!
        }
        _CalendarShield24 = ImageVector.Builder(
            name = "CalendarShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8.5f)
                verticalLineToRelative(4.11f)
                arcToRelative(3.16f, 3.16f, 0f, false, true, -1f, -0.38f)
                curveToRelative(-0.33f, -0.19f, -0.66f, -0.45f, -1f, -0.8f)
                arcToRelative(1.39f, 1.39f, 0f, false, false, -2f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.6f, 1.24f)
                curveToRelative(-0.81f, 0f, -1.4f, 0.67f, -1.4f, 1.41f)
                verticalLineToRelative(2.8f)
                curveToRelative(0.04f, 1.15f, 0.3f, 2.2f, 0.82f, 3.1f)
                curveToRelative(0.2f, 0.37f, 0.44f, 0.71f, 0.72f, 1.02f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveTo(18f, 12f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.28f, 0.12f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.32f, 1.55f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(2.77f)
                curveToRelative(0.04f, 1.01f, 0.27f, 1.9f, 0.69f, 2.65f)
                curveToRelative(0.32f, 0.58f, 0.76f, 1.08f, 1.31f, 1.5f)
                curveToRelative(0.52f, 0.4f, 1.15f, 0.73f, 1.87f, 0.98f)
                curveToRelative(0.09f, 0.03f, 0.18f, 0.03f, 0.26f, 0f)
                curveToRelative(2.56f, -0.89f, 3.87f, -2.71f, 3.87f, -5.4f)
                verticalLineTo(14f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.33f)
                arcToRelative(4.21f, 4.21f, 0f, false, true, -2.1f, -0.57f)
                arcToRelative(5.55f, 5.55f, 0f, false, true, -1.22f, -0.98f)
                arcTo(0.4f, 0.4f, 0f, false, false, 18f, 12f)
                close()
                moveToRelative(-0.25f, -9f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _CalendarShield24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield24: ImageVector? = null
