package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PunchClock: ImageVector
    get() {
        if (_PunchClock != null) {
            return _PunchClock!!
        }
        _PunchClock = ImageVector.Builder(
            name = "PunchClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 880f)
                quadTo(157f, 880f, 138.5f, 861.5f)
                quadTo(120f, 843f, 120f, 820f)
                lineTo(120f, 300f)
                quadTo(120f, 277f, 138.5f, 258.5f)
                quadTo(157f, 240f, 180f, 240f)
                lineTo(250f, 240f)
                lineTo(250f, 100f)
                quadTo(250f, 75f, 267.5f, 57.5f)
                quadTo(285f, 40f, 310f, 40f)
                lineTo(650f, 40f)
                quadTo(675f, 40f, 692.5f, 57.5f)
                quadTo(710f, 75f, 710f, 100f)
                lineTo(710f, 240f)
                lineTo(780f, 240f)
                quadTo(803f, 240f, 821.5f, 258.5f)
                quadTo(840f, 277f, 840f, 300f)
                lineTo(840f, 820f)
                quadTo(840f, 843f, 821.5f, 861.5f)
                quadTo(803f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(310f, 240f)
                lineTo(650f, 240f)
                lineTo(650f, 100f)
                lineTo(310f, 100f)
                lineTo(310f, 240f)
                close()
                moveTo(480f, 740f)
                quadTo(555f, 740f, 607.5f, 687.5f)
                quadTo(660f, 635f, 660f, 560f)
                quadTo(660f, 485f, 607.5f, 432.5f)
                quadTo(555f, 380f, 480f, 380f)
                quadTo(405f, 380f, 352.5f, 432.5f)
                quadTo(300f, 485f, 300f, 560f)
                quadTo(300f, 635f, 352.5f, 687.5f)
                quadTo(405f, 740f, 480f, 740f)
                close()
                moveTo(500f, 552f)
                lineTo(500f, 480f)
                quadTo(500f, 472f, 494f, 466f)
                quadTo(488f, 460f, 480f, 460f)
                quadTo(472f, 460f, 466f, 466f)
                quadTo(460f, 472f, 460f, 480f)
                lineTo(460f, 556f)
                quadTo(460f, 562f, 462f, 567f)
                quadTo(464f, 572f, 469f, 577f)
                lineTo(512f, 620f)
                quadTo(518f, 626f, 526f, 626f)
                quadTo(534f, 626f, 540f, 620f)
                quadTo(546f, 614f, 546f, 606f)
                quadTo(546f, 598f, 540f, 592f)
                lineTo(500f, 552f)
                close()
            }
        }.build()
        return _PunchClock!!
    }

@Suppress("ObjectPropertyName")
private var _PunchClock: ImageVector? = null
