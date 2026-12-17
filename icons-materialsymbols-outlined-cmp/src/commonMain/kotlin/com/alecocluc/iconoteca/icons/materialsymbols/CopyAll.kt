package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CopyAll: ImageVector
    get() {
        if (_CopyAll != null) {
            return _CopyAll!!
        }
        _CopyAll = ImageVector.Builder(
            name = "CopyAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 720f)
                lineTo(120f, 660f)
                lineTo(180f, 660f)
                lineTo(180f, 720f)
                lineTo(120f, 720f)
                close()
                moveTo(120f, 560f)
                lineTo(120f, 500f)
                lineTo(180f, 500f)
                lineTo(180f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(120f, 400f)
                lineTo(120f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 400f)
                lineTo(120f, 400f)
                close()
                moveTo(280f, 880f)
                lineTo(280f, 820f)
                lineTo(340f, 820f)
                lineTo(340f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(340f, 720f)
                quadTo(316f, 720f, 298f, 702f)
                quadTo(280f, 684f, 280f, 660f)
                lineTo(280f, 140f)
                quadTo(280f, 116f, 298f, 98f)
                quadTo(316f, 80f, 340f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 660f)
                quadTo(800f, 684f, 782f, 702f)
                quadTo(764f, 720f, 740f, 720f)
                lineTo(340f, 720f)
                close()
                moveTo(340f, 660f)
                lineTo(740f, 660f)
                lineTo(740f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 660f)
                close()
                moveTo(440f, 880f)
                lineTo(440f, 820f)
                lineTo(500f, 820f)
                lineTo(500f, 880f)
                lineTo(440f, 880f)
                close()
                moveTo(180f, 880f)
                quadTo(155.25f, 880f, 137.63f, 862.37f)
                quadTo(120f, 844.75f, 120f, 820f)
                lineTo(180f, 820f)
                lineTo(180f, 880f)
                close()
                moveTo(600f, 880f)
                lineTo(600f, 820f)
                lineTo(660f, 820f)
                quadTo(660f, 845f, 642.38f, 862.5f)
                quadTo(624.75f, 880f, 600f, 880f)
                close()
                moveTo(120f, 240f)
                quadTo(120f, 215.25f, 137.63f, 197.62f)
                quadTo(155.25f, 180f, 180f, 180f)
                lineTo(180f, 240f)
                lineTo(120f, 240f)
                close()
                moveTo(540f, 400f)
                close()
            }
        }.build()
        return _CopyAll!!
    }

@Suppress("ObjectPropertyName")
private var _CopyAll: ImageVector? = null
