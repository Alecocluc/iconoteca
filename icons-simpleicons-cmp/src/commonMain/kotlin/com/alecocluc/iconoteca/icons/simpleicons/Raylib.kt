package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Raylib: ImageVector
    get() {
        if (_Raylib != null) {
            return _Raylib!!
        }
        _Raylib = ImageVector.Builder(
            name = "Raylib",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(1.5f, 1.5f)
                horizontalLineToRelative(21f)
                verticalLineToRelative(21f)
                horizontalLineToRelative(-21f)
                verticalLineToRelative(-21f)
                close()
                moveToRelative(14.813f, 15.469f)
                verticalLineToRelative(3.281f)
                horizontalLineToRelative(0.937f)
                verticalLineToRelative(-0.469f)
                horizontalLineToRelative(-0.469f)
                verticalLineTo(16.97f)
                horizontalLineToRelative(-0.468f)
                close()
                moveToRelative(1.406f, 0f)
                verticalLineToRelative(0.468f)
                horizontalLineToRelative(0.468f)
                verticalLineToRelative(-0.468f)
                horizontalLineToRelative(-0.468f)
                close()
                moveToRelative(0.937f, 0f)
                verticalLineToRelative(3.281f)
                horizontalLineTo(21f)
                verticalLineToRelative(-2.344f)
                horizontalLineToRelative(-1.875f)
                verticalLineToRelative(-0.937f)
                horizontalLineToRelative(-0.469f)
                close()
                moveToRelative(-10.781f, 0.937f)
                verticalLineToRelative(2.344f)
                horizontalLineToRelative(0.469f)
                verticalLineToRelative(-1.875f)
                horizontalLineToRelative(1.875f)
                verticalLineToRelative(-0.469f)
                horizontalLineTo(7.875f)
                close()
                moveToRelative(2.813f, 0f)
                verticalLineToRelative(0.469f)
                horizontalLineToRelative(1.874f)
                verticalLineToRelative(0.469f)
                horizontalLineToRelative(-1.874f)
                verticalLineToRelative(1.406f)
                horizontalLineToRelative(2.343f)
                verticalLineToRelative(-2.344f)
                horizontalLineToRelative(-2.344f)
                close()
                moveToRelative(2.812f, 0f)
                verticalLineToRelative(2.344f)
                horizontalLineToRelative(1.875f)
                verticalLineToRelative(0.469f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(0.468f)
                horizontalLineToRelative(2.344f)
                verticalLineToRelative(-3.28f)
                horizontalLineToRelative(-0.469f)
                verticalLineToRelative(1.874f)
                horizontalLineToRelative(-1.406f)
                verticalLineToRelative(-1.875f)
                horizontalLineTo(13.5f)
                close()
                moveToRelative(4.219f, 0f)
                verticalLineToRelative(2.344f)
                horizontalLineToRelative(0.468f)
                verticalLineToRelative(-2.344f)
                horizontalLineToRelative(-0.468f)
                close()
                moveToRelative(1.406f, 0.469f)
                horizontalLineToRelative(1.406f)
                verticalLineToRelative(1.406f)
                horizontalLineToRelative(-1.406f)
                verticalLineToRelative(-1.406f)
                close()
                moveToRelative(-7.969f, 0.938f)
                horizontalLineToRelative(1.406f)
                verticalLineToRelative(0.468f)
                horizontalLineToRelative(-1.406f)
                verticalLineToRelative(-0.468f)
                close()
            }
        }.build()
        return _Raylib!!
    }

@Suppress("ObjectPropertyName")
private var _Raylib: ImageVector? = null
