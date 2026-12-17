package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatColorFill: ImageVector
    get() {
        if (_FormatColorFill != null) {
            return _FormatColorFill!!
        }
        _FormatColorFill = ImageVector.Builder(
            name = "FormatColorFill",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 21f)
                lineTo(646f, 348f)
                quadTo(669f, 370.8f, 669f, 404.5f)
                quadTo(669f, 438.2f, 646f, 461f)
                lineTo(468f, 639f)
                quadTo(445f, 662f, 414f, 662f)
                quadTo(383f, 662f, 360f, 639f)
                lineTo(182f, 461f)
                quadTo(159f, 438.23f, 159f, 404.56f)
                quadTo(159f, 370.9f, 182f, 348.12f)
                lineTo(371f, 159f)
                lineTo(276f, 64f)
                quadTo(267f, 54.73f, 267.5f, 42.36f)
                quadTo(268f, 30f, 277f, 20.61f)
                quadTo(286f, 12f, 298.5f, 12f)
                quadTo(311f, 12f, 320f, 21f)
                close()
                moveTo(414f, 202f)
                lineTo(215f, 401f)
                lineTo(613f, 401f)
                lineTo(414f, 202f)
                close()
                moveTo(701f, 657.85f)
                quadTo(680f, 636.7f, 680f, 607f)
                quadTo(680f, 589.65f, 688f, 569.83f)
                quadTo(696f, 550f, 710f, 529f)
                quadTo(718f, 516f, 729.5f, 501f)
                quadTo(741f, 486f, 752f, 473f)
                quadTo(763f, 486f, 774.5f, 501f)
                quadTo(786f, 516f, 794f, 529f)
                quadTo(808f, 550f, 816f, 569.83f)
                quadTo(824f, 589.65f, 824f, 607f)
                quadTo(824f, 636.7f, 802.79f, 657.85f)
                quadTo(781.58f, 679f, 751.79f, 679f)
                quadTo(722f, 679f, 701f, 657.85f)
                close()
                moveTo(140f, 961f)
                quadTo(115.25f, 961f, 97.63f, 943.12f)
                quadTo(80f, 925.23f, 80f, 900.12f)
                quadTo(80f, 875f, 97.92f, 857.5f)
                quadTo(115.84f, 840f, 141f, 840f)
                lineTo(820f, 840f)
                quadTo(844.75f, 840f, 862.38f, 857.68f)
                quadTo(880f, 875.35f, 880f, 900.18f)
                quadTo(880f, 925f, 862.08f, 943f)
                quadTo(844.16f, 961f, 819f, 961f)
                lineTo(140f, 961f)
                close()
            }
        }.build()
        return _FormatColorFill!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorFill: ImageVector? = null
