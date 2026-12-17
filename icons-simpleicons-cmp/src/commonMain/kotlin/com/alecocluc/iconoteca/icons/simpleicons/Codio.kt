package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codio: ImageVector
    get() {
        if (_Codio != null) {
            return _Codio!!
        }
        _Codio = ImageVector.Builder(
            name = "Codio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.997f, 24f)
                lineTo(1.605f, 17.997f)
                verticalLineToRelative(-12f)
                lineTo(12f, 0f)
                lineToRelative(10.396f, 5.997f)
                lineTo(16.5f, 9.402f)
                lineTo(12f, 6.8f)
                lineTo(7.496f, 9.4f)
                verticalLineToRelative(5.2f)
                lineToRelative(4.502f, 2.6f)
                lineToRelative(4.5f, -2.6f)
                lineToRelative(5.895f, 3.397f)
                lineTo(12.003f, 24f)
                horizontalLineToRelative(-0.006f)
                close()
            }
        }.build()
        return _Codio!!
    }

@Suppress("ObjectPropertyName")
private var _Codio: ImageVector? = null
