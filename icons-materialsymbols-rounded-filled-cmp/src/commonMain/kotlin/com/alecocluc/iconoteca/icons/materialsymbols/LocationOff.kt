package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocationOff: ImageVector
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
                moveTo(458.5f, 856.5f)
                quadTo(448f, 853f, 440f, 845f)
                quadTo(398f, 807f, 349f, 757.5f)
                quadTo(300f, 708f, 258f, 651f)
                quadTo(216f, 594f, 188f, 532f)
                quadTo(160f, 470f, 160f, 408f)
                quadTo(160f, 370f, 166.5f, 336.5f)
                quadTo(173f, 303f, 186f, 273f)
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38f, 112f)
                quadTo(38f, 100f, 47f, 91f)
                quadTo(56f, 82f, 68.5f, 82f)
                quadTo(81f, 82f, 90f, 91f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 863.5f, 876.5f)
                quadTo(863f, 889f, 854f, 898f)
                quadTo(845f, 907f, 833f, 907f)
                quadTo(821f, 907f, 812f, 898f)
                lineTo(640f, 726f)
                quadTo(614f, 755f, 584.5f, 785f)
                quadTo(555f, 815f, 520f, 845f)
                quadTo(512f, 853f, 501.5f, 856.5f)
                quadTo(491f, 860f, 480f, 860f)
                quadTo(469f, 860f, 458.5f, 856.5f)
                close()
                moveTo(480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 451f, 785.5f, 496f)
                quadTo(771f, 541f, 742f, 591f)
                quadTo(733f, 607f, 715f, 609f)
                quadTo(697f, 611f, 684f, 598f)
                lineTo(532f, 446f)
                quadTo(540f, 437f, 545f, 425.5f)
                quadTo(550f, 414f, 550f, 400f)
                quadTo(550f, 385f, 545f, 372.5f)
                quadTo(540f, 360f, 530f, 350f)
                quadTo(520f, 340f, 507.5f, 335f)
                quadTo(495f, 330f, 480f, 330f)
                quadTo(466f, 330f, 454.5f, 335f)
                quadTo(443f, 340f, 434f, 348f)
                lineTo(288f, 202f)
                quadTo(274f, 188f, 275.5f, 170f)
                quadTo(277f, 152f, 291f, 141f)
                quadTo(332f, 112f, 380.5f, 96f)
                quadTo(429f, 80f, 480f, 80f)
                close()
            }
        }.build()
        return _LocationOff!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff: ImageVector? = null
