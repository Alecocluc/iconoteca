package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Adidas: ImageVector
    get() {
        if (_Adidas != null) {
            return _Adidas!!
        }
        _Adidas = ImageVector.Builder(
            name = "Adidas",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 19.535f)
                lineToRelative(-8.697f, -15.07f)
                lineToRelative(-4.659f, 2.687f)
                lineToRelative(7.145f, 12.383f)
                close()
                moveToRelative(-8.287f, 0f)
                lineTo(9.969f, 9.59f)
                lineTo(5.31f, 12.277f)
                lineToRelative(4.192f, 7.258f)
                close()
                moveTo(4.658f, 14.723f)
                lineToRelative(2.776f, 4.812f)
                horizontalLineTo(1.223f)
                lineTo(0f, 17.41f)
                close()
            }
        }.build()
        return _Adidas!!
    }

@Suppress("ObjectPropertyName")
private var _Adidas: ImageVector? = null
