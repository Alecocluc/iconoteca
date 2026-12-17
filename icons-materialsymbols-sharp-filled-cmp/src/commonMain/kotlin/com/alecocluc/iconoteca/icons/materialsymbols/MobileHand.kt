package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MobileHand: ImageVector
    get() {
        if (_MobileHand != null) {
            return _MobileHand!!
        }
        _MobileHand = ImageVector.Builder(
            name = "MobileHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(678f, 80f)
                lineTo(678f, 260f)
                lineTo(578f, 260f)
                lineTo(578f, 606f)
                lineTo(413f, 540f)
                lineTo(319f, 638f)
                lineTo(522f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(637f, 880f)
                quadTo(620f, 880f, 605f, 874f)
                quadTo(590f, 868f, 579f, 855f)
                lineTo(399f, 640f)
                lineTo(428f, 610f)
                lineTo(638f, 696f)
                lineTo(638f, 320f)
                lineTo(678f, 320f)
                lineTo(800f, 442f)
                lineTo(800f, 760f)
                quadTo(800f, 810f, 765f, 845f)
                quadTo(730f, 880f, 680f, 880f)
                lineTo(637f, 880f)
                close()
                moveTo(440.5f, 271.5f)
                quadTo(449f, 263f, 449f, 250f)
                quadTo(449f, 237f, 440.5f, 228.5f)
                quadTo(432f, 220f, 419f, 220f)
                quadTo(406f, 220f, 397.5f, 228.5f)
                quadTo(389f, 237f, 389f, 250f)
                quadTo(389f, 263f, 397.5f, 271.5f)
                quadTo(406f, 280f, 419f, 280f)
                quadTo(432f, 280f, 440.5f, 271.5f)
                close()
            }
        }.build()
        return _MobileHand!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHand: ImageVector? = null
