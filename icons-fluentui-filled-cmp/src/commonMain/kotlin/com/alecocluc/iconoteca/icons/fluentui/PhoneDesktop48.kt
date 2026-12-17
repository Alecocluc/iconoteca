package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneDesktop48: ImageVector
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
                moveTo(9f, 8.25f)
                curveTo(9f, 5.9f, 10.9f, 4f, 13.25f, 4f)
                horizontalLineToRelative(26.5f)
                curveTo(42.1f, 4f, 44f, 5.9f, 44f, 8.25f)
                verticalLineToRelative(17.5f)
                curveTo(44f, 28.1f, 42.1f, 30f, 39.75f, 30f)
                horizontalLineTo(32f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(22f)
                verticalLineTo(35f)
                horizontalLineToRelative(7.5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(22f)
                verticalLineToRelative(-8.75f)
                curveTo(22f, 17.8f, 19.2f, 15f, 15.75f, 15f)
                horizontalLineTo(9f)
                verticalLineTo(8.25f)
                close()
                moveToRelative(-5f, 13f)
                curveTo(4f, 18.9f, 5.9f, 17f, 8.25f, 17f)
                horizontalLineToRelative(7.5f)
                curveTo(18.1f, 17f, 20f, 18.9f, 20f, 21.25f)
                verticalLineToRelative(18.5f)
                curveTo(20f, 42.1f, 18.1f, 44f, 15.75f, 44f)
                horizontalLineToRelative(-7.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 39.75f)
                verticalLineToRelative(-18.5f)
                close()
                moveToRelative(5.5f, 17f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                close()
            }
        }.build()
        return _PhoneDesktop48!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDesktop48: ImageVector? = null
