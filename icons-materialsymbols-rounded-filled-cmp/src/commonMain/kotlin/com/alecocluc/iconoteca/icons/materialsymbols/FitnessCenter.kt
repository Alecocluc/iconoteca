package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FitnessCenter: ImageVector
    get() {
        if (_FitnessCenter != null) {
            return _FitnessCenter!!
        }
        _FitnessCenter = ImageVector.Builder(
            name = "FitnessCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(268f, 310f)
                lineTo(147f, 431f)
                quadTo(138f, 440f, 126f, 440f)
                quadTo(114f, 440f, 105f, 431f)
                quadTo(97f, 423f, 96.5f, 410.5f)
                quadTo(96f, 398f, 104f, 389f)
                lineTo(140f, 352f)
                lineTo(105f, 317f)
                quadTo(96f, 308f, 96f, 296f)
                quadTo(96f, 284f, 105f, 275f)
                lineTo(169f, 211f)
                lineTo(148f, 190f)
                quadTo(139f, 181f, 139f, 169f)
                quadTo(139f, 157f, 148f, 148f)
                quadTo(156f, 140f, 168.5f, 139.5f)
                quadTo(181f, 139f, 190f, 147f)
                lineTo(212f, 168f)
                lineTo(275f, 105f)
                quadTo(284f, 96f, 296f, 96f)
                quadTo(308f, 96f, 317f, 105f)
                lineTo(352f, 140f)
                lineTo(389f, 104f)
                quadTo(398f, 96f, 410f, 96f)
                quadTo(422f, 96f, 431f, 105f)
                quadTo(440f, 114f, 440f, 126f)
                quadTo(440f, 138f, 431f, 147f)
                lineTo(310f, 268f)
                lineTo(692f, 650f)
                lineTo(813f, 529f)
                quadTo(822f, 520f, 834f, 520f)
                quadTo(846f, 520f, 855f, 529f)
                quadTo(863f, 537f, 863.5f, 549.5f)
                quadTo(864f, 562f, 856f, 571f)
                lineTo(820f, 608f)
                lineTo(855f, 643f)
                quadTo(864f, 652f, 864f, 664f)
                quadTo(864f, 676f, 855f, 685f)
                lineTo(790f, 750f)
                lineTo(811f, 771f)
                quadTo(820f, 780f, 820f, 792f)
                quadTo(820f, 804f, 811f, 813f)
                quadTo(802f, 822f, 790f, 822f)
                quadTo(778f, 822f, 769f, 813f)
                lineTo(748f, 792f)
                lineTo(685f, 855f)
                quadTo(676f, 864f, 664f, 864f)
                quadTo(652f, 864f, 643f, 855f)
                lineTo(608f, 820f)
                lineTo(571f, 856f)
                quadTo(562f, 864f, 550f, 864f)
                quadTo(538f, 864f, 529f, 855f)
                quadTo(520f, 846f, 520f, 834f)
                quadTo(520f, 822f, 529f, 813f)
                lineTo(650f, 692f)
                lineTo(268f, 310f)
                close()
            }
        }.build()
        return _FitnessCenter!!
    }

@Suppress("ObjectPropertyName")
private var _FitnessCenter: ImageVector? = null
