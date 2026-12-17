package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirplaneTicket: ImageVector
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
                moveTo(348f, 635f)
                lineTo(716f, 534f)
                quadTo(733f, 529f, 741f, 518f)
                quadTo(749f, 507f, 744f, 490f)
                quadTo(739f, 473f, 726f, 466.5f)
                quadTo(713f, 460f, 697f, 464f)
                lineTo(594f, 491f)
                lineTo(428f, 329f)
                lineTo(376f, 341f)
                lineTo(479f, 522f)
                lineTo(368f, 553f)
                lineTo(316f, 510f)
                lineTo(287f, 520f)
                lineTo(348f, 635f)
                close()
                moveTo(820f, 800f)
                lineTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 587f)
                quadTo(117f, 579f, 141.5f, 549.5f)
                quadTo(166f, 520f, 166f, 480f)
                quadTo(166f, 440f, 141.5f, 410f)
                quadTo(117f, 380f, 80f, 373f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 765f, 862.5f, 782.5f)
                quadTo(845f, 800f, 820f, 800f)
                close()
            }
        }.build()
        return _AirplaneTicket!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneTicket: ImageVector? = null
