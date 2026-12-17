package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneTablet24: ImageVector
    get() {
        if (_PhoneTablet24 != null) {
            return _PhoneTablet24!!
        }
        _PhoneTablet24 = ImageVector.Builder(
            name = "PhoneTablet24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 7f)
                curveTo(9.22f, 7f, 10f, 7.78f, 10f, 8.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(2.78f, 20f, 2f, 19.22f, 2f, 18.25f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 7.78f, 2.78f, 7f, 3.75f, 7f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveToRelative(-2f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.6f)
                close()
                moveToRelative(13.5f, -12f)
                curveToRelative(1.19f, 0f, 2.16f, 0.93f, 2.24f, 2.1f)
                verticalLineToRelative(8.65f)
                curveToRelative(0f, 1.2f, -0.92f, 2.17f, -2.09f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                verticalLineToRelative(-8.6f)
                curveToRelative(0f, -0.38f, -0.27f, -0.7f, -0.64f, -0.74f)
                lineToRelative(-0.1f, -0.01f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.33f, 0f, -0.6f, 0.2f, -0.7f, 0.5f)
                horizontalLineTo(6f)
                arcTo(2.25f, 2.25f, 0f, false, true, 8.1f, 4f)
                horizontalLineToRelative(11.66f)
                close()
                moveToRelative(-4.5f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                close()
            }
        }.build()
        return _PhoneTablet24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneTablet24: ImageVector? = null
