package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Playstationportable: ImageVector
    get() {
        if (_Playstationportable != null) {
            return _Playstationportable!!
        }
        _Playstationportable = ImageVector.Builder(
            name = "Playstationportable",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 9.93f)
                verticalLineToRelative(0.296f)
                horizontalLineToRelative(7.182f)
                verticalLineToRelative(1.626f)
                horizontalLineTo(0.001f)
                verticalLineToRelative(2.217f)
                horizontalLineToRelative(0.295f)
                verticalLineToRelative(-1.921f)
                horizontalLineToRelative(7.182f)
                verticalLineTo(9.93f)
                close()
                moveToRelative(11.29f, 0f)
                verticalLineToRelative(3.844f)
                horizontalLineTo(7.478f)
                verticalLineToRelative(0.296f)
                horizontalLineToRelative(4.124f)
                verticalLineToRelative(-3.844f)
                horizontalLineToRelative(3.813f)
                verticalLineTo(9.93f)
                close()
                moveToRelative(5.233f, 0f)
                verticalLineToRelative(0.296f)
                horizontalLineToRelative(7.182f)
                verticalLineToRelative(1.626f)
                horizontalLineToRelative(-7.182f)
                verticalLineToRelative(2.217f)
                horizontalLineToRelative(0.296f)
                verticalLineToRelative(-1.921f)
                horizontalLineTo(24f)
                verticalLineTo(9.93f)
                close()
            }
        }.build()
        return _Playstationportable!!
    }

@Suppress("ObjectPropertyName")
private var _Playstationportable: ImageVector? = null
