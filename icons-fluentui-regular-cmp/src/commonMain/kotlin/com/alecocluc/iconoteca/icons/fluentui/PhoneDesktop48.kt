package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneDesktop48: ImageVector
    get() {
        if (_PhoneDesktop48 != null) {
            return _PhoneDesktop48!!
        }
        _PhoneDesktop48 = ImageVector.Builder(
            name = "PhoneDesktop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.25f, 4f)
                arcTo(4.25f, 4.25f, 0f, false, false, 9f, 8.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(26.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(17.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(22f)
                verticalLineTo(30f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(22f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(12.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(32f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(7.75f)
                curveTo(42.1f, 30f, 44f, 28.1f, 44f, 25.75f)
                verticalLineTo(8.25f)
                curveTo(44f, 5.9f, 42.1f, 4f, 39.75f, 4f)
                horizontalLineToRelative(-26.5f)
                close()
                moveTo(9.5f, 38.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(8.25f, 17f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 21.25f)
                verticalLineToRelative(18.5f)
                curveTo(4f, 42.1f, 5.9f, 44f, 8.25f, 44f)
                horizontalLineToRelative(7.5f)
                curveTo(18.1f, 44f, 20f, 42.1f, 20f, 39.75f)
                verticalLineToRelative(-18.5f)
                curveTo(20f, 18.9f, 18.1f, 17f, 15.75f, 17f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(6.5f, 21.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-18.5f)
                close()
            }
        }.build()
        return _PhoneDesktop48!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDesktop48: ImageVector? = null
