package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Hd: ImageVector
    get() {
        if (_Hd != null) {
            return _Hd!!
        }
        _Hd = ImageVector.Builder(
            name = "Hd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 603f)
                lineTo(290f, 603f)
                lineTo(290f, 514f)
                lineTo(390f, 514f)
                lineTo(390f, 603f)
                lineTo(440f, 603f)
                lineTo(440f, 357f)
                lineTo(390f, 357f)
                lineTo(390f, 464f)
                lineTo(290f, 464f)
                lineTo(290f, 357f)
                lineTo(240f, 357f)
                lineTo(240f, 603f)
                close()
                moveTo(520f, 603f)
                lineTo(670f, 603f)
                quadTo(690f, 603f, 705f, 588f)
                quadTo(720f, 573f, 720f, 553f)
                lineTo(720f, 407f)
                quadTo(720f, 387f, 705f, 372f)
                quadTo(690f, 357f, 670f, 357f)
                lineTo(520f, 357f)
                lineTo(520f, 603f)
                close()
                moveTo(570f, 553f)
                lineTo(570f, 407f)
                lineTo(670f, 407f)
                lineTo(670f, 553f)
                lineTo(570f, 553f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
        return _Hd!!
    }

@Suppress("ObjectPropertyName")
private var _Hd: ImageVector? = null
