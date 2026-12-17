package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationOff: ImageVector
    get() {
        if (_LocationOff != null) {
            return _LocationOff!!
        }
        _LocationOff = ImageVector.Builder(
            name = "LocationOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(640f, 726f)
                quadTo(607f, 763f, 567.5f, 801.5f)
                quadTo(528f, 840f, 480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 370f, 167f, 336f)
                quadTo(174f, 302f, 187f, 272f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(717f, 631f)
                lineTo(532f, 446f)
                quadTo(540f, 437f, 545f, 425.5f)
                quadTo(550f, 414f, 550f, 400f)
                quadTo(550f, 371f, 529.5f, 350.5f)
                quadTo(509f, 330f, 480f, 330f)
                quadTo(466f, 330f, 454.5f, 335f)
                quadTo(443f, 340f, 434f, 348f)
                lineTo(256f, 170f)
                quadTo(301f, 126f, 359f, 103f)
                quadTo(417f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 459f, 779.5f, 514.5f)
                quadTo(759f, 570f, 717f, 631f)
                close()
            }
        }.build()
        return _LocationOff!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff: ImageVector? = null
