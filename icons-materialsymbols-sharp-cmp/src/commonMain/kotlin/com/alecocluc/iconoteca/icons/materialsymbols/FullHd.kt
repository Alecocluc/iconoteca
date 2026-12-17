package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FullHd: ImageVector
    get() {
        if (_FullHd != null) {
            return _FullHd!!
        }
        _FullHd = ImageVector.Builder(
            name = "FullHd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385f, 603f)
                lineTo(435f, 603f)
                lineTo(435f, 514f)
                lineTo(515f, 514f)
                lineTo(515f, 603f)
                lineTo(565f, 603f)
                lineTo(565f, 357f)
                lineTo(515f, 357f)
                lineTo(515f, 464f)
                lineTo(435f, 464f)
                lineTo(435f, 357f)
                lineTo(385f, 357f)
                lineTo(385f, 603f)
                close()
                moveTo(605f, 603f)
                lineTo(760f, 603f)
                lineTo(785f, 578f)
                lineTo(785f, 382f)
                lineTo(760f, 357f)
                lineTo(605f, 357f)
                lineTo(605f, 603f)
                close()
                moveTo(655f, 553f)
                lineTo(655f, 407f)
                lineTo(735f, 407f)
                lineTo(735f, 553f)
                lineTo(655f, 553f)
                close()
                moveTo(175f, 603f)
                lineTo(225f, 603f)
                lineTo(225f, 514f)
                lineTo(325f, 514f)
                lineTo(325f, 464f)
                lineTo(225f, 464f)
                lineTo(225f, 407f)
                lineTo(345f, 407f)
                lineTo(345f, 357f)
                lineTo(175f, 357f)
                lineTo(175f, 603f)
                close()
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(100f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
                moveTo(100f, 740f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
            }
        }.build()
        return _FullHd!!
    }

@Suppress("ObjectPropertyName")
private var _FullHd: ImageVector? = null
