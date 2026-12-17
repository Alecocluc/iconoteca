package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Tsv: ImageVector
    get() {
        if (_Tsv != null) {
            return _Tsv!!
        }
        _Tsv = ImageVector.Builder(
            name = "Tsv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 603f)
                lineTo(295f, 603f)
                lineTo(295f, 407f)
                lineTo(353f, 407f)
                lineTo(353f, 357f)
                lineTo(186f, 357f)
                lineTo(186f, 407f)
                lineTo(245f, 407f)
                lineTo(245f, 603f)
                close()
                moveTo(383f, 603f)
                lineTo(543f, 603f)
                lineTo(543f, 461f)
                lineTo(433f, 461f)
                lineTo(433f, 407f)
                lineTo(543f, 407f)
                lineTo(543f, 357f)
                lineTo(383f, 357f)
                lineTo(383f, 501f)
                lineTo(493f, 501f)
                lineTo(493f, 553f)
                lineTo(383f, 553f)
                lineTo(383f, 603f)
                close()
                moveTo(641f, 603f)
                lineTo(698f, 603f)
                lineTo(773f, 357f)
                lineTo(723f, 357f)
                lineTo(670f, 540f)
                lineTo(623f, 357f)
                lineTo(573f, 357f)
                lineTo(641f, 603f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Tsv!!
    }

@Suppress("ObjectPropertyName")
private var _Tsv: ImageVector? = null
