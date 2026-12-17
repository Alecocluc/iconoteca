package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PersonHeart: ImageVector
    get() {
        if (_PersonHeart != null) {
            return _PersonHeart!!
        }
        _PersonHeart = ImageVector.Builder(
            name = "PersonHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 740f)
                close()
                moveTo(228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                quadTo(487f, 540f, 493.5f, 539.5f)
                quadTo(500f, 539f, 506f, 541f)
                quadTo(519f, 545f, 523.5f, 558f)
                quadTo(528f, 571f, 523f, 583f)
                quadTo(518f, 595f, 506f, 598f)
                quadTo(494f, 601f, 480f, 600f)
                quadTo(423f, 595f, 369f, 609f)
                quadTo(315f, 623f, 252f, 654f)
                quadTo(238f, 661f, 229f, 675.5f)
                quadTo(220f, 690f, 220f, 706f)
                lineTo(220f, 740f)
                lineTo(559f, 740f)
                quadTo(573f, 740f, 580.5f, 749.5f)
                quadTo(588f, 759f, 588f, 770f)
                quadTo(588f, 781f, 581f, 790.5f)
                quadTo(574f, 800f, 559f, 800f)
                lineTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                close()
                moveTo(372f, 437f)
                quadTo(330f, 395f, 330f, 329f)
                quadTo(330f, 263f, 372f, 221f)
                quadTo(414f, 179f, 480f, 179f)
                quadTo(546f, 179f, 588f, 221f)
                quadTo(630f, 263f, 630f, 329f)
                quadTo(630f, 395f, 588f, 437f)
                quadTo(546f, 479f, 480f, 479f)
                quadTo(414f, 479f, 372f, 437f)
                close()
                moveTo(544.5f, 393.5f)
                quadTo(570f, 368f, 570f, 329f)
                quadTo(570f, 290f, 544.5f, 264.5f)
                quadTo(519f, 239f, 480f, 239f)
                quadTo(441f, 239f, 415.5f, 264.5f)
                quadTo(390f, 290f, 390f, 329f)
                quadTo(390f, 368f, 415.5f, 393.5f)
                quadTo(441f, 419f, 480f, 419f)
                quadTo(519f, 419f, 544.5f, 393.5f)
                close()
                moveTo(480f, 329f)
                close()
                moveTo(716f, 568f)
                quadTo(736f, 548f, 752.5f, 534f)
                quadTo(769f, 520f, 798f, 520f)
                quadTo(835f, 520f, 857.5f, 545.5f)
                quadTo(880f, 571f, 880f, 603f)
                quadTo(880f, 618f, 874f, 633f)
                quadTo(868f, 648f, 856f, 660f)
                lineTo(737f, 779f)
                quadTo(728f, 788f, 716f, 788f)
                quadTo(704f, 788f, 695f, 779f)
                lineTo(576f, 660f)
                quadTo(563f, 647f, 557.5f, 632f)
                quadTo(552f, 617f, 552f, 602f)
                quadTo(552f, 570f, 575f, 545f)
                quadTo(598f, 520f, 634f, 520f)
                quadTo(662f, 520f, 678f, 533f)
                quadTo(694f, 546f, 716f, 568f)
                close()
            }
        }.build()
        return _PersonHeart!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart: ImageVector? = null
