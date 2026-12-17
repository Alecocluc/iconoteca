package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Villa: ImageVector
    get() {
        if (_Villa != null) {
            return _Villa!!
        }
        _Villa = ImageVector.Builder(
            name = "Villa",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 780f)
                lineTo(120f, 359f)
                quadTo(120f, 340.33f, 130.43f, 325.03f)
                quadTo(140.86f, 309.72f, 158f, 303f)
                lineTo(594f, 135f)
                quadTo(609f, 129f, 622f, 138.07f)
                quadTo(635f, 147.13f, 635f, 163f)
                lineTo(635f, 480f)
                lineTo(720f, 480f)
                quadTo(720f, 455.25f, 737.68f, 437.62f)
                quadTo(755.35f, 420f, 780.18f, 420f)
                quadTo(805f, 420f, 822.5f, 437.62f)
                quadTo(840f, 455.25f, 840f, 480f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(370f, 780f)
                lineTo(370f, 540f)
                quadTo(370f, 515.25f, 387.63f, 497.62f)
                quadTo(405.25f, 480f, 430f, 480f)
                lineTo(575f, 480f)
                lineTo(575f, 207f)
                lineTo(180f, 359f)
                lineTo(180f, 780f)
                close()
                moveTo(430f, 780f)
                lineTo(575f, 780f)
                lineTo(575f, 700f)
                quadTo(575f, 687.25f, 583.68f, 678.62f)
                quadTo(592.35f, 670f, 605.18f, 670f)
                quadTo(618f, 670f, 626.5f, 678.62f)
                quadTo(635f, 687.25f, 635f, 700f)
                lineTo(635f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 540f)
                lineTo(430f, 540f)
                lineTo(430f, 780f)
                close()
                moveTo(378f, 493f)
                close()
                moveTo(605f, 660f)
                close()
                moveTo(605f, 660f)
                close()
            }
        }.build()
        return _Villa!!
    }

@Suppress("ObjectPropertyName")
private var _Villa: ImageVector? = null
