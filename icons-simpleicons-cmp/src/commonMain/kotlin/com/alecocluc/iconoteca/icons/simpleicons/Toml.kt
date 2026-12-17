package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Toml: ImageVector
    get() {
        if (_Toml != null) {
            return _Toml!!
        }
        _Toml = ImageVector.Builder(
            name = "Toml",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.014f, 0f)
                horizontalLineToRelative(5.34f)
                verticalLineToRelative(2.652f)
                horizontalLineTo(2.888f)
                verticalLineToRelative(18.681f)
                horizontalLineToRelative(2.468f)
                verticalLineTo(24f)
                horizontalLineTo(0.015f)
                verticalLineTo(0f)
                close()
                moveToRelative(17.622f, 5.049f)
                verticalLineToRelative(2.78f)
                horizontalLineToRelative(-4.274f)
                verticalLineToRelative(12.935f)
                horizontalLineToRelative(-3.008f)
                verticalLineTo(7.83f)
                horizontalLineTo(6.059f)
                verticalLineTo(5.05f)
                horizontalLineToRelative(11.577f)
                close()
                moveTo(23.986f, 24f)
                horizontalLineToRelative(-5.34f)
                verticalLineToRelative(-2.652f)
                horizontalLineToRelative(2.467f)
                verticalLineTo(2.667f)
                horizontalLineToRelative(-2.468f)
                verticalLineTo(0f)
                horizontalLineToRelative(5.34f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _Toml!!
    }

@Suppress("ObjectPropertyName")
private var _Toml: ImageVector? = null
