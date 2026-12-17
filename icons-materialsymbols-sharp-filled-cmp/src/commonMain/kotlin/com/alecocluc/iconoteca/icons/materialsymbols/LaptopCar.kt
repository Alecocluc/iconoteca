package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.LaptopCar: ImageVector
    get() {
        if (_LaptopCar != null) {
            return _LaptopCar!!
        }
        _LaptopCar = ImageVector.Builder(
            name = "LaptopCar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(413f, 880f)
                lineTo(413f, 631f)
                lineTo(476f, 446f)
                lineTo(817f, 446f)
                lineTo(880f, 631f)
                lineTo(880f, 880f)
                lineTo(814f, 880f)
                lineTo(814f, 813f)
                lineTo(479f, 813f)
                lineTo(479f, 880f)
                lineTo(413f, 880f)
                close()
                moveTo(466f, 601f)
                lineTo(827f, 601f)
                lineTo(789f, 486f)
                lineTo(504f, 486f)
                lineTo(466f, 601f)
                close()
                moveTo(540f, 747f)
                quadTo(557f, 747f, 568f, 736f)
                quadTo(579f, 725f, 579f, 708f)
                quadTo(579f, 691f, 568f, 680f)
                quadTo(557f, 669f, 540f, 669f)
                quadTo(523f, 669f, 512f, 680f)
                quadTo(501f, 691f, 501f, 708f)
                quadTo(501f, 725f, 512f, 736f)
                quadTo(523f, 747f, 540f, 747f)
                close()
                moveTo(753f, 747f)
                quadTo(770f, 747f, 781f, 736f)
                quadTo(792f, 725f, 792f, 708f)
                quadTo(792f, 691f, 781f, 680f)
                quadTo(770f, 669f, 753f, 669f)
                quadTo(736f, 669f, 725f, 680f)
                quadTo(714f, 691f, 714f, 708f)
                quadTo(714f, 725f, 725f, 736f)
                quadTo(736f, 747f, 753f, 747f)
                close()
                moveTo(40f, 800f)
                lineTo(40f, 710f)
                lineTo(120f, 710f)
                lineTo(120f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 386f)
                lineTo(433f, 386f)
                lineTo(353f, 621f)
                lineTo(353f, 800f)
                lineTo(40f, 800f)
                close()
            }
        }.build()
        return _LaptopCar!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopCar: ImageVector? = null
