package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SnippetFolder: ImageVector
    get() {
        if (_SnippetFolder != null) {
            return _SnippetFolder!!
        }
        _SnippetFolder = ImageVector.Builder(
            name = "SnippetFolder",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(560f, 620f)
                lineTo(560f, 400f)
                lineTo(635f, 400f)
                lineTo(700f, 465f)
                lineTo(700f, 620f)
                lineTo(560f, 620f)
                close()
                moveTo(530f, 680f)
                lineTo(730f, 680f)
                quadTo(742.75f, 680f, 751.38f, 671.37f)
                quadTo(760f, 662.75f, 760f, 650f)
                lineTo(760f, 452f)
                quadTo(760f, 446.43f, 758f, 441.22f)
                quadTo(756f, 436f, 751f, 431f)
                lineTo(669f, 349f)
                quadTo(664f, 344f, 658.78f, 342f)
                quadTo(653.57f, 340f, 648f, 340f)
                lineTo(530f, 340f)
                quadTo(517.25f, 340f, 508.63f, 348.62f)
                quadTo(500f, 357.25f, 500f, 370f)
                lineTo(500f, 650f)
                quadTo(500f, 662.75f, 508.63f, 671.37f)
                quadTo(517.25f, 680f, 530f, 680f)
                close()
            }
        }.build()
        return _SnippetFolder!!
    }

@Suppress("ObjectPropertyName")
private var _SnippetFolder: ImageVector? = null
