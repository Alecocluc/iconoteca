package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CarFanLowRight: ImageVector
    get() {
        if (_CarFanLowRight != null) {
            return _CarFanLowRight!!
        }
        _CarFanLowRight = ImageVector.Builder(
            name = "CarFanLowRight",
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
                quadTo(746f, 362f, 771.47f, 341.5f)
                quadTo(796.93f, 321f, 829f, 321f)
                quadTo(872.6f, 321f, 900.3f, 354.5f)
                quadTo(928f, 388f, 920f, 432f)
                lineTo(865f, 718f)
                lineTo(541.23f, 718f)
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
                moveTo(269f, 464f)
                lineTo(80f, 274f)
                lineTo(122f, 232f)
                lineTo(239f, 349f)
                lineTo(239f, 80f)
                lineTo(299f, 80f)
                lineTo(299f, 348f)
                lineTo(418f, 232f)
                lineTo(460f, 274f)
                lineTo(269f, 464f)
                close()
            }
        }.build()
        return _CarFanLowRight!!
    }

@Suppress("ObjectPropertyName")
private var _CarFanLowRight: ImageVector? = null
