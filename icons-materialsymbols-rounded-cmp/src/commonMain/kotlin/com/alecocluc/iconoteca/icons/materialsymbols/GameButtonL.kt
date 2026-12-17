package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GameButtonL: ImageVector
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
                quadTo(80f, 250.47f, 124.5f, 205.24f)
                quadTo(169f, 160f, 233f, 160f)
                lineTo(727f, 160f)
                quadTo(791f, 160f, 835.5f, 205.24f)
                quadTo(880f, 250.47f, 880f, 314f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 314f)
                quadTo(820f, 275.22f, 793f, 247.61f)
                quadTo(766f, 220f, 727f, 220f)
                lineTo(233f, 220f)
                quadTo(194f, 220f, 167f, 247.61f)
                quadTo(140f, 275.22f, 140f, 314f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(140f, 740f)
                close()
                moveTo(474f, 575f)
                lineTo(474f, 365.41f)
                quadTo(474f, 354f, 467f, 347f)
                quadTo(460f, 340f, 449f, 340f)
                quadTo(438f, 340f, 431f, 347f)
                quadTo(424f, 354f, 424f, 365f)
                lineTo(424f, 591f)
                quadTo(424f, 603.75f, 432.63f, 612.37f)
                quadTo(441.25f, 621f, 454f, 621f)
                lineTo(574f, 621f)
                quadTo(583.73f, 621f, 590.37f, 614.31f)
                quadTo(597f, 607.62f, 597f, 597.81f)
                quadTo(597f, 588f, 590.37f, 581.5f)
                quadTo(583.73f, 575f, 574f, 575f)
                lineTo(474f, 575f)
                close()
            }
        }.build()
        return _GameButtonL!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonL: ImageVector? = null
