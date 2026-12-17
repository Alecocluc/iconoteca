package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ArticleShortcut: ImageVector
    get() {
        if (_ArticleShortcut != null) {
            return _ArticleShortcut!!
        }
        _ArticleShortcut = ImageVector.Builder(
            name = "ArticleShortcut",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 681f)
                lineTo(552f, 681f)
                lineTo(552f, 621f)
                lineTo(360f, 621f)
                lineTo(360f, 681f)
                close()
                moveTo(360f, 510f)
                lineTo(683f, 510f)
                lineTo(683f, 450f)
                lineTo(360f, 450f)
                lineTo(360f, 510f)
                close()
                moveTo(277f, 339f)
                lineTo(683f, 339f)
                lineTo(683f, 279f)
                lineTo(277f, 279f)
                lineTo(277f, 339f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(255f, 880f)
                quadTo(180.16f, 880f, 127.58f, 828f)
                quadTo(75f, 776f, 75f, 701f)
                quadTo(75f, 648f, 102f, 605.5f)
                quadTo(129f, 563f, 174f, 540f)
                lineTo(80f, 540f)
                lineTo(80f, 480f)
                lineTo(300f, 480f)
                lineTo(300f, 700f)
                lineTo(240f, 700f)
                lineTo(240f, 581f)
                quadTo(195f, 586f, 165f, 620f)
                quadTo(135f, 654f, 135f, 700f)
                quadTo(135f, 750.18f, 170f, 785.09f)
                quadTo(205f, 820f, 255f, 820f)
                lineTo(255f, 880f)
                close()
                moveTo(360f, 840f)
                lineTo(360f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 420f)
                lineTo(120f, 420f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(360f, 840f)
                close()
            }
        }.build()
        return _ArticleShortcut!!
    }

@Suppress("ObjectPropertyName")
private var _ArticleShortcut: ImageVector? = null
