package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarDay20: ImageVector
    get() {
        if (_CalendarDay20 != null) {
            return _CalendarDay20!!
        }
        _CalendarDay20 = ImageVector.Builder(
            name = "CalendarDay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-1.78f, 6f)
                horizontalLineTo(7.28f)
                curveToRelative(-0.44f, 0f, -0.6f, 0.05f, -0.77f, 0.13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.38f, 0.38f)
                curveToRelative(-0.07f, 0.14f, -0.12f, 0.29f, -0.13f, 0.62f)
                verticalLineToRelative(2.59f)
                curveToRelative(0f, 0.44f, 0.05f, 0.6f, 0.13f, 0.77f)
                curveToRelative(0.1f, 0.16f, 0.22f, 0.29f, 0.38f, 0.38f)
                curveToRelative(0.14f, 0.07f, 0.29f, 0.12f, 0.62f, 0.13f)
                horizontalLineTo(12.72f)
                curveToRelative(0.44f, 0f, 0.6f, -0.05f, 0.77f, -0.13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.38f, -0.38f)
                curveToRelative(0.07f, -0.14f, 0.12f, -0.29f, 0.13f, -0.62f)
                verticalLineToRelative(-2.59f)
                curveToRelative(0f, -0.44f, -0.05f, -0.6f, -0.13f, -0.77f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.38f, -0.38f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, -0.62f, -0.13f)
                horizontalLineToRelative(-0.15f)
                close()
                moveToRelative(0.2f, 1f)
                horizontalLineToRelative(0.07f)
                verticalLineTo(13f)
                horizontalLineTo(7.01f)
                verticalLineToRelative(-2.98f)
                horizontalLineToRelative(5.9f)
                close()
                moveToRelative(0.58f, -4f)
                horizontalLineTo(6.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.09f)
                close()
            }
        }.build()
        return _CalendarDay20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarDay20: ImageVector? = null
