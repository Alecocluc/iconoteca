package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Unsubscribe: ImageVector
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
                lineTo(820f, 280f)
                lineTo(820f, 220f)
                lineTo(480f, 433f)
                lineTo(140f, 220f)
                lineTo(140f, 280f)
                lineTo(480f, 497f)
                close()
                moveTo(640.5f, 866f)
                quadTo(586f, 812f, 586f, 734f)
                quadTo(586f, 656f, 640.5f, 601f)
                quadTo(695f, 546f, 773f, 546f)
                quadTo(851f, 546f, 905.5f, 601f)
                quadTo(960f, 656f, 960f, 734f)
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
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 511f)
                quadTo(855f, 498f, 828f, 492f)
                quadTo(801f, 486f, 773f, 486f)
                quadTo(669f, 486f, 597.5f, 560.5f)
                quadTo(526f, 635f, 526f, 740f)
                quadTo(526f, 755f, 528f, 770f)
                quadTo(530f, 785f, 535f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _Unsubscribe!!
    }

@Suppress("ObjectPropertyName")
private var _Unsubscribe: ImageVector? = null
