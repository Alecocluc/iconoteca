package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CarFanMidRight: ImageVector
    get() {
        if (_CarFanMidRight != null) {
            return _CarFanMidRight!!
        }
        _CarFanMidRight = ImageVector.Builder(
            name = "CarFanMidRight",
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
                lineTo(512f, 647f)
                quadTo(520.17f, 632.75f, 533.91f, 624.87f)
                quadTo(547.66f, 617f, 564f, 617f)
                lineTo(675f, 617f)
                lineTo(737f, 394f)
                quadTo(746f, 362f, 771.47f, 341.5f)
                quadTo(796.93f, 321f, 829f, 321f)
                quadTo(872.6f, 321f, 900.3f, 354.5f)
                quadTo(928f, 388f, 920f, 432f)
                lineTo(874f, 670f)
                quadTo(870.27f, 691f, 853.46f, 704.5f)
                quadTo(836.66f, 718f, 815f, 718f)
                lineTo(541f, 718f)
                lineTo(422f, 920f)
                close()
                moveTo(849.2f, 262f)
                quadTo(820f, 262f, 799f, 241.2f)
                quadTo(778f, 220.41f, 778f, 191.2f)
                quadTo(778f, 162f, 798.8f, 141f)
                quadTo(819.59f, 120f, 848.8f, 120f)
                quadTo(878f, 120f, 899f, 140.8f)
                quadTo(920f, 161.59f, 920f, 190.8f)
                quadTo(920f, 220f, 899.2f, 241f)
                quadTo(878.41f, 262f, 849.2f, 262f)
                close()
                moveTo(274f, 460f)
                lineTo(232f, 418f)
                lineTo(348f, 299f)
                lineTo(80f, 299f)
                lineTo(80f, 239f)
                lineTo(349f, 239f)
                lineTo(232f, 122f)
                lineTo(274f, 80f)
                lineTo(464f, 269f)
                lineTo(274f, 460f)
                close()
            }
        }.build()
        return _CarFanMidRight!!
    }

@Suppress("ObjectPropertyName")
private var _CarFanMidRight: ImageVector? = null
