package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Unsubscribe: ImageVector
    get() {
        if (_Unsubscribe != null) {
            return _Unsubscribe!!
        }
        _Unsubscribe = ImageVector.Builder(
            name = "Unsubscribe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 497f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(526f, 740f)
                quadTo(526f, 754f, 528.5f, 770.5f)
                quadTo(531f, 787f, 535f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(843f, 160f, 861.5f, 178.5f)
                quadTo(880f, 197f, 880f, 220f)
                lineTo(880f, 511f)
                quadTo(869f, 505f, 851.5f, 499.5f)
                quadTo(834f, 494f, 820f, 491f)
                lineTo(820f, 280f)
                lineTo(480f, 497f)
                close()
                moveTo(480f, 433f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(480f, 433f)
                close()
                moveTo(640.5f, 866f)
                quadTo(586f, 812f, 586f, 733.99f)
                quadTo(586f, 655.97f, 640.5f, 600.99f)
                quadTo(695f, 546f, 773f, 546f)
                quadTo(851f, 546f, 905.5f, 600.99f)
                quadTo(960f, 655.97f, 960f, 733.99f)
                quadTo(960f, 812f, 905.5f, 866f)
                quadTo(851f, 920f, 773f, 920f)
                quadTo(695f, 920f, 640.5f, 866f)
                close()
                moveTo(660f, 750f)
                lineTo(886f, 750f)
                lineTo(886f, 710f)
                lineTo(660f, 710f)
                lineTo(660f, 750f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Unsubscribe!!
    }

@Suppress("ObjectPropertyName")
private var _Unsubscribe: ImageVector? = null
