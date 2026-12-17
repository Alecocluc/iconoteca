package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Earthquake: ImageVector
    get() {
        if (_Earthquake != null) {
            return _Earthquake!!
        }
        _Earthquake = ImageVector.Builder(
            name = "Earthquake",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360.5f, 880f)
                quadTo(350f, 880f, 342.02f, 874.37f)
                quadTo(334.04f, 868.75f, 331f, 859f)
                lineTo(228f, 510f)
                lineTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(250f, 450f)
                quadTo(259.92f, 450f, 267.93f, 455.62f)
                quadTo(275.95f, 461.25f, 279f, 471f)
                lineTo(355f, 727f)
                lineTo(491f, 104f)
                quadTo(493f, 93f, 501.25f, 86.5f)
                quadTo(509.5f, 80f, 520f, 80f)
                quadTo(530.5f, 80f, 538.75f, 86f)
                quadTo(547f, 92f, 549f, 103f)
                lineTo(643f, 526f)
                lineTo(711f, 301f)
                quadTo(714.06f, 291.25f, 722.09f, 285.62f)
                quadTo(730.12f, 280f, 740.06f, 280f)
                quadTo(750f, 280f, 757.5f, 285f)
                quadTo(765f, 290f, 768f, 299f)
                lineTo(822f, 450f)
                lineTo(850f, 450f)
                quadTo(862.75f, 450f, 871.38f, 458.68f)
                quadTo(880f, 467.35f, 880f, 480.18f)
                quadTo(880f, 493f, 871.38f, 501.5f)
                quadTo(862.75f, 510f, 850f, 510f)
                lineTo(800f, 510f)
                quadTo(790.15f, 510f, 782.58f, 504.5f)
                quadTo(775f, 499f, 772f, 490f)
                lineTo(742f, 407f)
                lineTo(668f, 659f)
                quadTo(665.11f, 668.63f, 657.17f, 674.81f)
                quadTo(649.22f, 681f, 639.11f, 680f)
                quadTo(629f, 679f, 621f, 673f)
                quadTo(613f, 667f, 611f, 657f)
                lineTo(520f, 255f)
                lineTo(389f, 857f)
                quadTo(386.75f, 867.39f, 378.88f, 873.32f)
                quadTo(371f, 879.26f, 360.5f, 880f)
                close()
            }
        }.build()
        return _Earthquake!!
    }

@Suppress("ObjectPropertyName")
private var _Earthquake: ImageVector? = null
