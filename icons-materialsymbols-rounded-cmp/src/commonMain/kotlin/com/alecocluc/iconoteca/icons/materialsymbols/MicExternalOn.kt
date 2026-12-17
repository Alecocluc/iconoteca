package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MicExternalOn: ImageVector
    get() {
        if (_MicExternalOn != null) {
            return _MicExternalOn!!
        }
        _MicExternalOn = ImageVector.Builder(
            name = "MicExternalOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 268f)
                quadTo(170f, 253f, 165f, 234f)
                quadTo(160f, 215f, 160f, 195f)
                quadTo(160f, 147f, 193f, 113.5f)
                quadTo(226f, 80f, 274f, 80f)
                quadTo(322f, 80f, 355f, 113.5f)
                quadTo(388f, 147f, 388f, 195f)
                quadTo(388f, 215f, 383f, 234f)
                quadTo(378f, 253f, 364f, 268f)
                lineTo(184f, 268f)
                close()
                moveTo(396f, 880f)
                quadTo(332f, 880f, 286.5f, 835f)
                quadTo(241f, 790f, 241f, 725f)
                lineTo(234f, 725f)
                quadTo(223f, 725f, 214f, 717f)
                quadTo(205f, 709f, 204f, 698f)
                lineTo(170f, 342f)
                quadTo(168f, 328f, 177f, 318.5f)
                quadTo(186f, 309f, 200f, 309f)
                lineTo(348f, 309f)
                quadTo(362f, 309f, 371f, 318.5f)
                quadTo(380f, 328f, 378f, 342f)
                lineTo(344f, 698f)
                quadTo(343f, 709f, 334f, 717f)
                quadTo(325f, 725f, 314f, 725f)
                lineTo(301f, 725f)
                quadTo(301f, 764f, 329f, 792f)
                quadTo(357f, 820f, 396f, 820f)
                quadTo(435f, 820f, 462.5f, 792f)
                quadTo(490f, 764f, 490f, 725f)
                lineTo(490f, 235f)
                quadTo(490f, 170f, 535f, 125f)
                quadTo(580f, 80f, 645f, 80f)
                quadTo(710f, 80f, 755f, 125f)
                quadTo(800f, 170f, 800f, 235f)
                lineTo(800f, 850f)
                quadTo(800f, 863f, 791.5f, 871.5f)
                quadTo(783f, 880f, 770f, 880f)
                quadTo(757f, 880f, 748.5f, 871.5f)
                quadTo(740f, 863f, 740f, 850f)
                lineTo(740f, 235f)
                quadTo(740f, 196f, 712f, 168f)
                quadTo(684f, 140f, 645f, 140f)
                quadTo(606f, 140f, 578f, 168f)
                quadTo(550f, 196f, 550f, 235f)
                lineTo(550f, 725f)
                quadTo(550f, 790f, 505f, 835f)
                quadTo(460f, 880f, 396f, 880f)
                close()
                moveTo(261f, 665f)
                lineTo(287f, 665f)
                lineTo(315f, 369f)
                lineTo(233f, 369f)
                lineTo(261f, 665f)
                close()
                moveTo(287f, 369f)
                lineTo(233f, 369f)
                lineTo(315f, 369f)
                lineTo(287f, 369f)
                close()
            }
        }.build()
        return _MicExternalOn!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOn: ImageVector? = null
