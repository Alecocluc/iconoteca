package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Earthquake: ImageVector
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
                moveTo(360f, 880f)
                quadTo(350f, 880f, 342f, 874.5f)
                quadTo(334f, 869f, 331f, 859f)
                lineTo(228f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(250f, 450f)
                quadTo(260f, 450f, 268f, 455.5f)
                quadTo(276f, 461f, 279f, 471f)
                lineTo(355f, 727f)
                lineTo(491f, 104f)
                quadTo(493f, 93f, 501f, 86.5f)
                quadTo(509f, 80f, 520f, 80f)
                quadTo(531f, 80f, 539f, 86f)
                quadTo(547f, 92f, 549f, 103f)
                lineTo(643f, 526f)
                lineTo(711f, 301f)
                quadTo(714f, 291f, 722f, 285.5f)
                quadTo(730f, 280f, 740f, 280f)
                quadTo(750f, 280f, 757.5f, 285f)
                quadTo(765f, 290f, 768f, 299f)
                lineTo(822f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(800f, 510f)
                quadTo(790f, 510f, 782.5f, 504.5f)
                quadTo(775f, 499f, 772f, 490f)
                lineTo(742f, 407f)
                lineTo(668f, 659f)
                quadTo(665f, 669f, 657f, 675f)
                quadTo(649f, 681f, 639f, 680f)
                quadTo(629f, 679f, 621f, 673f)
                quadTo(613f, 667f, 611f, 657f)
                lineTo(520f, 255f)
                lineTo(389f, 857f)
                quadTo(387f, 867f, 379f, 873f)
                quadTo(371f, 879f, 360f, 880f)
                close()
            }
        }.build()
        return _Earthquake!!
    }

@Suppress("ObjectPropertyName")
private var _Earthquake: ImageVector? = null
