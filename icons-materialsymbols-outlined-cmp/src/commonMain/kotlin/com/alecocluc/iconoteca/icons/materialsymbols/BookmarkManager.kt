package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BookmarkManager: ImageVector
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
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(844f, 220f, 862f, 238f)
                quadTo(880f, 256f, 880f, 280f)
                lineTo(880f, 474f)
                quadTo(866f, 466f, 851f, 463f)
                quadTo(836f, 460f, 820f, 460f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(500f, 740f)
                lineTo(500f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(781f, 537f)
                quadTo(790f, 528f, 801f, 524f)
                quadTo(812f, 520f, 823f, 520f)
                quadTo(835f, 520f, 846f, 524.5f)
                quadTo(857f, 529f, 866f, 538f)
                lineTo(903f, 575f)
                quadTo(912f, 584f, 916f, 595f)
                quadTo(920f, 606f, 920f, 617f)
                quadTo(920f, 628f, 915.5f, 639.5f)
                quadTo(911f, 651f, 902.09f, 660f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(860f, 617f)
                close()
                moveTo(620f, 820f)
                lineTo(658f, 820f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(620f, 782f)
                lineTo(620f, 820f)
                close()
                moveTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                close()
            }
        }.build()
        return _BookmarkManager!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkManager: ImageVector? = null
