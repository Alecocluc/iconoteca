package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vorondesign: ImageVector
    get() {
        if (_Vorondesign != null) {
            return _Vorondesign!!
        }
        _Vorondesign = ImageVector.Builder(
            name = "Vorondesign",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.6078f, 6f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.3922f, -6f)
                verticalLineTo(6f)
                lineTo(12.0001f, 0f)
                close()
                moveTo(8.3242f, 5.3765f)
                horizontalLineToRelative(3f)
                lineTo(7.5f, 12.0001f)
                horizontalLineToRelative(-3f)
                lineToRelative(3.8241f, -6.6236f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(3f)
                lineTo(9.676f, 18.6235f)
                horizontalLineToRelative(-3f)
                lineToRelative(7.6482f, -13.247f)
                close()
                moveToRelative(2.176f, 6.6236f)
                horizontalLineToRelative(3f)
                lineToRelative(-3.8242f, 6.6235f)
                horizontalLineToRelative(-3f)
                lineTo(16.5f, 12f)
                close()
            }
        }.build()
        return _Vorondesign!!
    }

@Suppress("ObjectPropertyName")
private var _Vorondesign: ImageVector? = null
