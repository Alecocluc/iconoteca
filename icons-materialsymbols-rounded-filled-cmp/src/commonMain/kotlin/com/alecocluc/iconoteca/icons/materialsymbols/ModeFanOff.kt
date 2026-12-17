package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ModeFanOff: ImageVector
    get() {
        if (_ModeFanOff != null) {
            return _ModeFanOff!!
        }
        _ModeFanOff = ImageVector.Builder(
            name = "ModeFanOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 179f)
                quadTo(640f, 207f, 628f, 232f)
                quadTo(616f, 257f, 593f, 272f)
                quadTo(559f, 295f, 547f, 318f)
                quadTo(535f, 341f, 524f, 377f)
                quadTo(519f, 394f, 502.5f, 397f)
                quadTo(486f, 400f, 475f, 388f)
                lineTo(331f, 243f)
                quadTo(325f, 237f, 323f, 228f)
                quadTo(321f, 219f, 323f, 210f)
                quadTo(343f, 138f, 404.5f, 109f)
                quadTo(466f, 80f, 535f, 80f)
                quadTo(578f, 80f, 609f, 108.5f)
                quadTo(640f, 137f, 640f, 179f)
                close()
                moveTo(719f, 320f)
                quadTo(795f, 320f, 837.5f, 386.5f)
                quadTo(880f, 453f, 880f, 536f)
                quadTo(880f, 580f, 850f, 611f)
                quadTo(820f, 642f, 777f, 640f)
                lineTo(739f, 639f)
                quadTo(732f, 639f, 726.5f, 636.5f)
                quadTo(721f, 634f, 716f, 629f)
                lineTo(522f, 435f)
                quadTo(510f, 422f, 516.5f, 406.5f)
                quadTo(523f, 391f, 537f, 385f)
                lineTo(654f, 333f)
                quadTo(669f, 326f, 685.5f, 323f)
                quadTo(702f, 320f, 719f, 320f)
                close()
                moveTo(424f, 880f)
                quadTo(373f, 880f, 346.5f, 849.5f)
                quadTo(320f, 819f, 320f, 780f)
                quadTo(320f, 754f, 331.5f, 729.5f)
                quadTo(343f, 705f, 367f, 689f)
                quadTo(389f, 675f, 403.5f, 651.5f)
                quadTo(418f, 628f, 425f, 587f)
                quadTo(424f, 585f, 423.5f, 585f)
                lineTo(422f, 585f)
                lineTo(306f, 626f)
                quadTo(289f, 632f, 273f, 636f)
                quadTo(257f, 640f, 240f, 640f)
                quadTo(177f, 640f, 128.5f, 585f)
                quadTo(80f, 530f, 80f, 424f)
                quadTo(80f, 373f, 110.5f, 346.5f)
                quadTo(141f, 320f, 179f, 320f)
                quadTo(202f, 320f, 224.5f, 325.5f)
                quadTo(247f, 331f, 262f, 348f)
                lineTo(89f, 175f)
                quadTo(80f, 166f, 80f, 153.5f)
                quadTo(80f, 141f, 89f, 132f)
                quadTo(98f, 123f, 110.5f, 123f)
                quadTo(123f, 123f, 132f, 132f)
                lineTo(828f, 828f)
                quadTo(837f, 837f, 837f, 849f)
                quadTo(837f, 861f, 828f, 870f)
                quadTo(819f, 879f, 806.5f, 879f)
                quadTo(794f, 879f, 785f, 870f)
                lineTo(640f, 725f)
                quadTo(636f, 787f, 581.5f, 833.5f)
                quadTo(527f, 880f, 424f, 880f)
                close()
            }
        }.build()
        return _ModeFanOff!!
    }

@Suppress("ObjectPropertyName")
private var _ModeFanOff: ImageVector? = null
