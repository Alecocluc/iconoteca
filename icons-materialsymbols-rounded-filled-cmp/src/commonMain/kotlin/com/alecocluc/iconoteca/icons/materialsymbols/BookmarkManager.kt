package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BookmarkManager: ImageVector
    get() {
        if (_BookmarkManager != null) {
            return _BookmarkManager!!
        }
        _BookmarkManager = ImageVector.Builder(
            name = "BookmarkManager",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408f, 160f, 419.5f, 165f)
                quadTo(431f, 170f, 439f, 178f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(844f, 220f, 862f, 238f)
                quadTo(880f, 256f, 880f, 280f)
                lineTo(880f, 436f)
                quadTo(880f, 450f, 869f, 457.5f)
                quadTo(858f, 465f, 844f, 462f)
                quadTo(838f, 461f, 832f, 460.5f)
                quadTo(826f, 460f, 820f, 460f)
                quadTo(798f, 461f, 777f, 469.5f)
                quadTo(756f, 478f, 739f, 495f)
                lineTo(518f, 714f)
                quadTo(510f, 722f, 505f, 733.5f)
                quadTo(500f, 745f, 500f, 757f)
                lineTo(500f, 770f)
                quadTo(500f, 783f, 491.5f, 791.5f)
                quadTo(483f, 800f, 470f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _BookmarkManager!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkManager: ImageVector? = null
