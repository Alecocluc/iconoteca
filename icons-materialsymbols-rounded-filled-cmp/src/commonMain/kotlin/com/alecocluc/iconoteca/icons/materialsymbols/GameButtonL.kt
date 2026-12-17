package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GameButtonL: ImageVector
    get() {
        if (_GameButtonL != null) {
            return _GameButtonL!!
        }
        _GameButtonL = ImageVector.Builder(
            name = "GameButtonL",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 740f)
                lineTo(80f, 314f)
                quadTo(80f, 250f, 124.5f, 205f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205f)
                quadTo(880f, 250f, 880f, 314f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                close()
                moveTo(474f, 575f)
                lineTo(474f, 365f)
                quadTo(474f, 354f, 467f, 347f)
                quadTo(460f, 340f, 449f, 340f)
                quadTo(438f, 340f, 431f, 347f)
                quadTo(424f, 354f, 424f, 365f)
                lineTo(424f, 591f)
                quadTo(424f, 604f, 432.5f, 612.5f)
                quadTo(441f, 621f, 454f, 621f)
                lineTo(574f, 621f)
                quadTo(584f, 621f, 590.5f, 614.5f)
                quadTo(597f, 608f, 597f, 598f)
                quadTo(597f, 588f, 590.5f, 581.5f)
                quadTo(584f, 575f, 574f, 575f)
                lineTo(474f, 575f)
                close()
            }
        }.build()
        return _GameButtonL!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonL: ImageVector? = null
