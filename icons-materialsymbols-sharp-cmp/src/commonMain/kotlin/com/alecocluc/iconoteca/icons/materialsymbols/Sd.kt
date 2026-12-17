package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Sd: ImageVector
    get() {
        if (_Sd != null) {
            return _Sd!!
        }
        _Sd = ImageVector.Builder(
            name = "Sd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(240f, 603f)
                lineTo(440f, 603f)
                lineTo(440f, 464f)
                lineTo(290f, 464f)
                lineTo(290f, 407f)
                lineTo(390f, 407f)
                lineTo(390f, 424f)
                lineTo(440f, 424f)
                lineTo(440f, 357f)
                lineTo(240f, 357f)
                lineTo(240f, 497f)
                lineTo(390f, 497f)
                lineTo(390f, 553f)
                lineTo(290f, 553f)
                lineTo(290f, 537f)
                lineTo(240f, 537f)
                lineTo(240f, 603f)
                close()
                moveTo(520f, 603f)
                lineTo(698f, 603f)
                lineTo(720f, 580f)
                lineTo(720f, 379f)
                lineTo(698f, 357f)
                lineTo(520f, 357f)
                lineTo(520f, 603f)
                close()
                moveTo(570f, 553f)
                lineTo(570f, 407f)
                lineTo(670f, 407f)
                lineTo(670f, 553f)
                lineTo(570f, 553f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Sd!!
    }

@Suppress("ObjectPropertyName")
private var _Sd: ImageVector? = null
