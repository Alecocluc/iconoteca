package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowTopLeft: ImageVector
    get() {
        if (_ArrowTopLeft != null) {
            return _ArrowTopLeft!!
        }
        _ArrowTopLeft = ImageVector.Builder(
            name = "ArrowTopLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 385f)
                lineTo(415f, 525f)
                quadTo(424f, 534f, 424f, 546.5f)
                quadTo(424f, 559f, 415.4f, 568.12f)
                quadTo(406.02f, 577.24f, 393.51f, 577.62f)
                quadTo(381f, 578f, 372f, 569f)
                lineTo(181f, 378f)
                quadTo(176f, 373f, 174f, 367.87f)
                quadTo(172f, 362.73f, 172f, 356.87f)
                quadTo(172f, 351f, 174f, 346f)
                quadTo(176f, 341f, 181f, 336f)
                lineTo(373f, 142f)
                quadTo(382.07f, 133f, 394.53f, 133f)
                quadTo(407f, 133f, 416f, 142f)
                quadTo(425f, 151f, 425f, 163f)
                quadTo(425f, 175f, 416f, 184f)
                lineTo(275f, 325f)
                lineTo(700f, 325f)
                quadTo(724.75f, 325f, 742.38f, 342.62f)
                quadTo(760f, 360.25f, 760f, 385f)
                lineTo(760f, 770f)
                quadTo(760f, 782.75f, 751.32f, 791.37f)
                quadTo(742.65f, 800f, 729.82f, 800f)
                quadTo(717f, 800f, 708.5f, 791.37f)
                quadTo(700f, 782.75f, 700f, 770f)
                lineTo(700f, 385f)
                lineTo(274f, 385f)
                close()
            }
        }.build()
        return _ArrowTopLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTopLeft: ImageVector? = null
