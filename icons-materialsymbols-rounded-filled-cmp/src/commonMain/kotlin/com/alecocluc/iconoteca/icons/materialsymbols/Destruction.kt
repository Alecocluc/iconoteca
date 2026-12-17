package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Destruction: ImageVector
    get() {
        if (_Destruction != null) {
            return _Destruction!!
        }
        _Destruction = ImageVector.Builder(
            name = "Destruction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 880f)
                quadTo(161f, 880f, 140.5f, 859.5f)
                quadTo(120f, 839f, 120f, 810f)
                lineTo(120f, 630f)
                quadTo(120f, 601f, 140.5f, 580.5f)
                quadTo(161f, 560f, 190f, 560f)
                lineTo(770f, 560f)
                quadTo(799f, 560f, 819.5f, 580.5f)
                quadTo(840f, 601f, 840f, 630f)
                lineTo(840f, 810f)
                quadTo(840f, 839f, 819.5f, 859.5f)
                quadTo(799f, 880f, 770f, 880f)
                lineTo(190f, 880f)
                close()
                moveTo(276f, 501f)
                quadTo(264f, 501f, 253f, 498f)
                quadTo(242f, 495f, 231f, 489f)
                lineTo(117f, 423f)
                quadTo(110f, 419f, 107f, 413f)
                quadTo(104f, 407f, 106f, 400f)
                quadTo(108f, 393f, 112.5f, 388.5f)
                quadTo(117f, 384f, 125f, 382f)
                lineTo(305f, 351f)
                lineTo(257f, 173f)
                quadTo(255f, 165f, 257.5f, 159f)
                quadTo(260f, 153f, 265f, 149f)
                quadTo(270f, 145f, 277f, 144.5f)
                quadTo(284f, 144f, 291f, 149f)
                lineTo(441f, 256f)
                lineTo(531f, 95f)
                quadTo(535f, 88f, 541f, 85f)
                quadTo(547f, 82f, 554f, 84f)
                quadTo(561f, 86f, 566f, 90f)
                quadTo(571f, 94f, 573f, 102f)
                lineTo(603f, 284f)
                lineTo(778f, 235f)
                quadTo(786f, 233f, 792.5f, 236f)
                quadTo(799f, 239f, 803f, 244f)
                quadTo(807f, 249f, 807.5f, 255.5f)
                quadTo(808f, 262f, 803f, 269f)
                lineTo(697f, 421f)
                lineTo(739f, 445f)
                quadTo(759f, 456f, 753f, 478.5f)
                quadTo(747f, 501f, 724f, 501f)
                lineTo(276f, 501f)
                close()
            }
        }.build()
        return _Destruction!!
    }

@Suppress("ObjectPropertyName")
private var _Destruction: ImageVector? = null
