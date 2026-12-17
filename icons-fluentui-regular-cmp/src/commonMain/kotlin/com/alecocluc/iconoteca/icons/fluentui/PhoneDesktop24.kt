package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneDesktop24: ImageVector
    get() {
        if (_PhoneDesktop24 != null) {
            return _PhoneDesktop24!!
        }
        _PhoneDesktop24 = ImageVector.Builder(
            name = "PhoneDesktop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 9f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4.5f)
                curveTo(2.78f, 22f, 2f, 21.22f, 2f, 20.25f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 9.78f, 2.78f, 9f, 3.75f, 9f)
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
                moveToRelative(13.5f, -16f)
                curveToRelative(1.19f, 0f, 2.16f, 0.93f, 2.24f, 2.1f)
                verticalLineToRelative(9.15f)
                curveToRelative(0f, 1.2f, -0.92f, 2.17f, -2.09f, 2.24f)
                lineToRelative(-0.15f, 0.01f)
                horizontalLineTo(16f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(11f)
                verticalLineTo(14f)
                horizontalLineToRelative(8.75f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                verticalLineToRelative(-9.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -0.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -1.2f, 0.92f, -2.17f, 2.1f, -2.24f)
                lineTo(6.25f, 2f)
                horizontalLineToRelative(13.5f)
                close()
            }
        }.build()
        return _PhoneDesktop24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDesktop24: ImageVector? = null
