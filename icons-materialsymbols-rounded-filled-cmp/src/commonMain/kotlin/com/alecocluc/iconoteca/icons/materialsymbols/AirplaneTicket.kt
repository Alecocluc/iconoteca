package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AirplaneTicket: ImageVector
    get() {
        if (_AirplaneTicket != null) {
            return _AirplaneTicket!!
        }
        _AirplaneTicket = ImageVector.Builder(
            name = "AirplaneTicket",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479f, 522f)
                lineTo(368f, 553f)
                lineTo(323f, 515f)
                quadTo(322f, 514f, 308f, 513f)
                lineTo(304f, 514f)
                quadTo(297f, 516f, 294.5f, 523f)
                quadTo(292f, 530f, 295f, 536f)
                lineTo(342f, 624f)
                quadTo(344f, 629f, 349.5f, 631.5f)
                quadTo(355f, 634f, 360f, 632f)
                lineTo(716f, 534f)
                quadTo(733f, 529f, 741f, 518f)
                quadTo(749f, 507f, 744f, 490f)
                quadTo(739f, 473f, 726f, 466.5f)
                quadTo(713f, 460f, 697f, 464f)
                lineTo(594f, 491f)
                lineTo(438f, 339f)
                quadTo(433f, 334f, 426.5f, 332f)
                quadTo(420f, 330f, 414f, 332f)
                lineTo(409f, 333f)
                quadTo(396f, 336f, 391.5f, 348f)
                quadTo(387f, 360f, 393f, 371f)
                lineTo(479f, 522f)
                close()
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 608f)
                quadTo(80f, 598f, 85.5f, 590.5f)
                quadTo(91f, 583f, 100f, 580f)
                quadTo(131f, 569f, 148.5f, 540.5f)
                quadTo(166f, 512f, 166f, 480f)
                quadTo(166f, 449f, 148.5f, 420f)
                quadTo(131f, 391f, 100f, 380f)
                quadTo(91f, 377f, 85.5f, 369.5f)
                quadTo(80f, 362f, 80f, 352f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _AirplaneTicket!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTicket: ImageVector? = null
