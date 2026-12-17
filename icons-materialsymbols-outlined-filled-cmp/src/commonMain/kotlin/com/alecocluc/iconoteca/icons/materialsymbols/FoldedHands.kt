package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FoldedHands: ImageVector
    get() {
        if (_FoldedHands != null) {
            return _FoldedHands!!
        }
        _FoldedHands = ImageVector.Builder(
            name = "FoldedHands",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 640f)
                lineTo(640f, 516f)
                lineTo(572f, 388f)
                quadTo(538f, 399f, 519f, 429f)
                quadTo(500f, 459f, 500f, 495f)
                lineTo(500f, 759f)
                lineTo(576f, 880f)
                lineTo(880f, 880f)
                lineTo(840f, 385f)
                lineTo(562f, 61f)
                quadTo(527f, 96f, 519f, 143f)
                quadTo(511f, 190f, 534f, 233f)
                lineTo(680f, 504f)
                lineTo(680f, 640f)
                lineTo(640f, 640f)
                close()
                moveTo(280f, 640f)
                lineTo(280f, 504f)
                lineTo(426f, 233f)
                quadTo(449f, 191f, 440.5f, 143.5f)
                quadTo(432f, 96f, 398f, 61f)
                lineTo(120f, 385f)
                lineTo(80f, 880f)
                lineTo(384f, 880f)
                lineTo(460f, 759f)
                lineTo(460f, 495f)
                quadTo(460f, 459f, 441f, 429f)
                quadTo(422f, 399f, 388f, 388f)
                lineTo(320f, 516f)
                lineTo(320f, 640f)
                lineTo(280f, 640f)
                close()
            }
        }.build()
        return _FoldedHands!!
    }

@Suppress("ObjectPropertyName")
private var _FoldedHands: ImageVector? = null
