package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocationOff: ImageVector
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
                moveTo(550f, 400f)
                quadTo(550f, 371.12f, 529.44f, 350.56f)
                quadTo(508.88f, 330f, 480f, 330f)
                quadTo(466f, 330f, 454.5f, 335f)
                quadTo(443f, 340f, 434f, 348f)
                lineTo(532f, 446f)
                quadTo(540f, 437f, 545f, 425.5f)
                quadTo(550f, 414f, 550f, 400f)
                close()
                moveTo(717f, 631f)
                lineTo(673f, 587f)
                quadTo(707f, 536f, 723.5f, 491f)
                quadTo(740f, 446f, 740f, 408f)
                quadTo(740f, 290.21f, 664.71f, 215.1f)
                quadTo(589.42f, 140f, 480f, 140f)
                quadTo(426f, 140f, 379.5f, 158.5f)
                quadTo(333f, 177f, 298f, 212f)
                lineTo(256f, 170f)
                quadTo(301f, 126f, 359.23f, 103f)
                quadTo(417.46f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 459f, 779.5f, 514.5f)
                quadTo(759f, 570f, 717f, 631f)
                close()
                moveTo(597f, 683f)
                lineTo(233f, 319f)
                quadTo(226f, 339f, 223f, 361.5f)
                quadTo(220f, 384f, 220f, 408f)
                quadTo(220f, 483f, 285f, 581.5f)
                quadTo(350f, 680f, 480f, 801f)
                quadTo(514f, 770f, 543f, 740.5f)
                quadTo(572f, 711f, 597f, 683f)
                close()
                moveTo(833f, 919f)
                lineTo(640f, 726f)
                quadTo(607f, 763f, 567.5f, 801.5f)
                quadTo(528f, 840f, 480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 370.31f, 166.5f, 336.16f)
                quadTo(173f, 302f, 186f, 272f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(415f, 501f)
                close()
                moveTo(486f, 400f)
                close()
            }
        }.build()
        return _LocationOff!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff: ImageVector? = null
