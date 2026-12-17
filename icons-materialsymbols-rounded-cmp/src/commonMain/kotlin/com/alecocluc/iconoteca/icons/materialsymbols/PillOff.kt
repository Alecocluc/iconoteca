package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PillOff: ImageVector
    get() {
        if (_PillOff != null) {
            return _PillOff!!
        }
        _PillOff = ImageVector.Builder(
            name = "PillOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 345f)
                quadTo(840f, 390f, 823f, 431f)
                quadTo(806f, 472f, 774f, 504f)
                lineTo(700f, 578f)
                quadTo(691f, 587f, 679f, 587f)
                quadTo(667f, 587f, 658f, 578f)
                quadTo(649f, 569f, 649f, 557f)
                quadTo(649f, 545f, 658f, 536f)
                lineTo(732f, 462f)
                quadTo(754.86f, 439.28f, 767.43f, 408.61f)
                quadTo(780f, 377.94f, 780f, 345f)
                quadTo(780f, 276f, 732f, 228f)
                quadTo(684f, 180f, 615.24f, 180f)
                quadTo(582f, 180f, 551.35f, 192.57f)
                quadTo(520.7f, 205.14f, 498f, 228f)
                lineTo(424f, 302f)
                quadTo(415f, 311f, 403f, 311f)
                quadTo(391f, 311f, 382f, 302f)
                quadTo(373f, 293f, 373f, 281f)
                quadTo(373f, 269f, 382f, 260f)
                lineTo(456f, 186f)
                quadTo(488f, 154f, 529f, 137f)
                quadTo(570f, 120f, 615f, 120f)
                quadTo(709f, 120f, 774.5f, 185.5f)
                quadTo(840f, 251f, 840f, 345f)
                close()
                moveTo(345f, 780f)
                quadTo(377f, 780f, 408.01f, 767.43f)
                quadTo(439.03f, 754.86f, 462f, 732f)
                lineTo(552f, 642f)
                lineTo(318f, 408f)
                lineTo(228.3f, 497.7f)
                quadTo(205f, 521f, 192.5f, 551.58f)
                quadTo(180f, 582.16f, 180f, 615f)
                quadTo(180f, 684f, 228f, 732f)
                quadTo(276f, 780f, 345f, 780f)
                close()
                moveTo(594f, 684f)
                lineTo(504f, 774f)
                quadTo(472f, 806f, 431f, 823f)
                quadTo(390f, 840f, 345f, 840f)
                quadTo(251f, 840f, 185.5f, 774.5f)
                quadTo(120f, 709f, 120f, 615f)
                quadTo(120f, 570f, 137f, 529f)
                quadTo(154f, 488f, 186f, 456f)
                lineTo(276f, 366f)
                lineTo(85f, 175f)
                quadTo(76f, 166f, 76f, 154f)
                quadTo(76f, 142f, 85f, 133f)
                quadTo(94f, 124f, 106.5f, 124f)
                quadTo(119f, 124f, 128f, 133f)
                lineTo(835f, 840f)
                quadTo(844f, 849f, 843.5f, 861f)
                quadTo(843f, 873f, 834f, 882f)
                quadTo(825f, 891f, 813f, 891f)
                quadTo(801f, 891f, 792f, 882f)
                lineTo(594f, 684f)
                close()
                moveTo(435f, 525f)
                close()
                moveTo(520f, 440f)
                close()
            }
        }.build()
        return _PillOff!!
    }

@Suppress("ObjectPropertyName")
private var _PillOff: ImageVector? = null
