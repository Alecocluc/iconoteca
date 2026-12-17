package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CarFanMidLowRight: ImageVector
    get() {
        if (_CarFanMidLowRight != null) {
            return _CarFanMidLowRight!!
        }
        _CarFanMidLowRight = ImageVector.Builder(
            name = "CarFanMidLowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(422f, 920f)
                lineTo(370f, 890f)
                lineTo(530f, 617f)
                lineTo(675f, 617f)
                lineTo(737f, 394f)
                quadTo(746f, 362f, 771.5f, 341.5f)
                quadTo(797f, 321f, 829f, 321f)
                quadTo(873f, 321f, 901f, 355f)
                quadTo(929f, 389f, 920f, 432f)
                lineTo(865f, 718f)
                lineTo(541f, 718f)
                lineTo(422f, 920f)
                close()
                moveTo(849f, 262f)
                quadTo(820f, 262f, 799f, 241f)
                quadTo(778f, 220f, 778f, 191f)
                quadTo(778f, 162f, 799f, 141f)
                quadTo(820f, 120f, 849f, 120f)
                quadTo(878f, 120f, 899f, 141f)
                quadTo(920f, 162f, 920f, 191f)
                quadTo(920f, 220f, 899f, 241f)
                quadTo(878f, 262f, 849f, 262f)
                close()
                moveTo(435f, 438f)
                lineTo(393f, 396f)
                lineTo(511f, 277f)
                lineTo(241f, 277f)
                lineTo(241f, 217f)
                lineTo(510f, 217f)
                lineTo(393f, 100f)
                lineTo(435f, 58f)
                lineTo(625f, 248f)
                lineTo(435f, 438f)
                close()
                moveTo(229f, 744f)
                lineTo(40f, 554f)
                lineTo(82f, 512f)
                lineTo(199f, 629f)
                lineTo(199f, 360f)
                lineTo(259f, 360f)
                lineTo(259f, 628f)
                lineTo(377f, 511f)
                lineTo(420f, 554f)
                lineTo(229f, 744f)
                close()
            }
        }.build()
        return _CarFanMidLowRight!!
    }

@Suppress("ObjectPropertyName")
private var _CarFanMidLowRight: ImageVector? = null
