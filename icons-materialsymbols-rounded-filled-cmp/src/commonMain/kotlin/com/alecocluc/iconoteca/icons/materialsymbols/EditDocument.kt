package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EditDocument: ImageVector
    get() {
        if (_EditDocument != null) {
            return _EditDocument!!
        }
        _EditDocument = ImageVector.Builder(
            name = "EditDocument",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(535f, 80f)
                quadTo(547f, 80f, 558.5f, 85f)
                quadTo(570f, 90f, 578f, 98f)
                lineTo(782f, 302f)
                quadTo(790f, 310f, 795f, 321.5f)
                quadTo(800f, 333f, 800f, 345f)
                lineTo(800f, 444f)
                quadTo(800f, 452f, 795f, 458.5f)
                quadTo(790f, 465f, 782f, 467f)
                quadTo(770f, 472f, 759f, 478.5f)
                quadTo(748f, 485f, 738f, 495f)
                lineTo(518f, 714f)
                quadTo(510f, 722f, 505f, 733.5f)
                quadTo(500f, 745f, 500f, 757f)
                lineTo(500f, 850f)
                quadTo(500f, 863f, 491.5f, 871.5f)
                quadTo(483f, 880f, 470f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(560f, 850f)
                lineTo(560f, 769f)
                quadTo(560f, 763f, 562f, 758f)
                quadTo(564f, 753f, 569f, 748f)
                lineTo(781f, 537f)
                quadTo(790f, 528f, 801f, 524f)
                quadTo(812f, 520f, 823f, 520f)
                quadTo(835f, 520f, 846f, 524.5f)
                quadTo(857f, 529f, 866f, 538f)
                lineTo(903f, 575f)
                quadTo(912f, 584f, 916f, 595f)
                quadTo(920f, 606f, 920f, 617f)
                quadTo(920f, 628f, 915.5f, 639.5f)
                quadTo(911f, 651f, 902f, 660f)
                lineTo(692f, 871f)
                quadTo(687f, 876f, 682f, 878f)
                quadTo(677f, 880f, 671f, 880f)
                lineTo(590f, 880f)
                quadTo(577f, 880f, 568.5f, 871.5f)
                quadTo(560f, 863f, 560f, 850f)
                close()
                moveTo(823f, 656f)
                lineTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(785f, 618f)
                lineTo(823f, 656f)
                close()
                moveTo(550f, 360f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                lineTo(520f, 330f)
                quadTo(520f, 343f, 528.5f, 351.5f)
                quadTo(537f, 360f, 550f, 360f)
                close()
            }
        }.build()
        return _EditDocument!!
    }

@Suppress("ObjectPropertyName")
private var _EditDocument: ImageVector? = null
