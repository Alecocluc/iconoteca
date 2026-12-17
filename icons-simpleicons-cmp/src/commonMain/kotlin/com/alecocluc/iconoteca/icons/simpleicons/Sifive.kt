package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sifive: ImageVector
    get() {
        if (_Sifive != null) {
            return _Sifive!!
        }
        _Sifive = ImageVector.Builder(
            name = "Sifive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.9056f, 12.4076f)
                lineTo(6.0245f, 2.737f)
                horizontalLineToRelative(11.9511f)
                lineToRelative(1.2129f, 3.7623f)
                horizontalLineTo(8.6317f)
                lineToRelative(-0.6751f, 2.1342f)
                horizontalLineToRelative(11.92f)
                lineToRelative(1.792f, 5.5583f)
                lineTo(12f, 21.319f)
                lineToRelative(-9.1888f, -6.7771f)
                horizontalLineToRelative(6.2049f)
                lineToRelative(2.9565f, 2.1805f)
                lineToRelative(5.8505f, -4.3125f)
                lineToRelative(-14.9175f, -0.0023f)
                close()
                moveTo(19.4166f, 0.4426f)
                horizontalLineTo(4.5835f)
                lineTo(0f, 14.7306f)
                lineToRelative(12f, 8.8268f)
                lineToRelative(12f, -8.8298f)
                lineTo(19.4165f, 0.4427f)
                close()
            }
        }.build()
        return _Sifive!!
    }

@Suppress("ObjectPropertyName")
private var _Sifive: ImageVector? = null
