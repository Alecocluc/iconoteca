package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Exposure: ImageVector
    get() {
        if (_Exposure != null) {
            return _Exposure!!
        }
        _Exposure = ImageVector.Builder(
            name = "Exposure",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(594f, 644f)
                lineTo(531f, 644f)
                quadTo(520.17f, 644f, 513.08f, 636.88f)
                quadTo(506f, 629.77f, 506f, 618.88f)
                quadTo(506f, 608f, 513.08f, 601f)
                quadTo(520.17f, 594f, 531f, 594f)
                lineTo(594f, 594f)
                lineTo(594f, 531f)
                quadTo(594f, 520.17f, 601.12f, 513.08f)
                quadTo(608.23f, 506f, 619.12f, 506f)
                quadTo(630f, 506f, 637f, 513.08f)
                quadTo(644f, 520.17f, 644f, 531f)
                lineTo(644f, 594f)
                lineTo(707f, 594f)
                quadTo(717.83f, 594f, 724.92f, 601.12f)
                quadTo(732f, 608.23f, 732f, 619.12f)
                quadTo(732f, 630f, 724.92f, 637f)
                quadTo(717.83f, 644f, 707f, 644f)
                lineTo(644f, 644f)
                lineTo(644f, 707f)
                quadTo(644f, 717.83f, 636.88f, 724.92f)
                quadTo(629.77f, 732f, 618.88f, 732f)
                quadTo(608f, 732f, 601f, 724.92f)
                quadTo(594f, 717.83f, 594f, 707f)
                lineTo(594f, 644f)
                close()
                moveTo(405f, 322f)
                quadTo(415.83f, 322f, 422.92f, 314.88f)
                quadTo(430f, 307.77f, 430f, 296.88f)
                quadTo(430f, 286f, 422.92f, 279f)
                quadTo(415.83f, 272f, 405f, 272f)
                lineTo(253f, 272f)
                quadTo(242.17f, 272f, 235.08f, 279.12f)
                quadTo(228f, 286.23f, 228f, 297.12f)
                quadTo(228f, 308f, 235.08f, 315f)
                quadTo(242.17f, 322f, 253f, 322f)
                lineTo(405f, 322f)
                close()
            }
        }.build()
        return _Exposure!!
    }

@Suppress("ObjectPropertyName")
private var _Exposure: ImageVector? = null
