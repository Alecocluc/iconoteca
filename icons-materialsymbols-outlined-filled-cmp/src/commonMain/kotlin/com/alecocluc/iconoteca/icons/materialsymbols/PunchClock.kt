package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PunchClock: ImageVector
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
                moveTo(120f, 880f)
                lineTo(120f, 240f)
                lineTo(250f, 240f)
                lineTo(250f, 40f)
                lineTo(710f, 40f)
                lineTo(710f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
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
                moveTo(526f, 634f)
                lineTo(554f, 606f)
                lineTo(500f, 552f)
                lineTo(500f, 460f)
                lineTo(460f, 460f)
                lineTo(460f, 568f)
                lineTo(526f, 634f)
                close()
            }
        }.build()
        return _PunchClock!!
    }

@Suppress("ObjectPropertyName")
private var _PunchClock: ImageVector? = null
