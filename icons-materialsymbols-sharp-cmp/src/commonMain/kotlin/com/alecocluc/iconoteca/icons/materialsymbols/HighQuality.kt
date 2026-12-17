package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HighQuality: ImageVector
    get() {
        if (_HighQuality != null) {
            return _HighQuality!!
        }
        _HighQuality = ImageVector.Builder(
            name = "HighQuality",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(595f, 668f)
                lineTo(645f, 668f)
                lineTo(645f, 603f)
                lineTo(720f, 603f)
                lineTo(720f, 357f)
                lineTo(520f, 357f)
                lineTo(520f, 603f)
                lineTo(595f, 603f)
                lineTo(595f, 668f)
                close()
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
                moveTo(570f, 553f)
                lineTo(570f, 407f)
                lineTo(670f, 407f)
                lineTo(670f, 553f)
                lineTo(570f, 553f)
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
        return _HighQuality!!
    }

@Suppress("ObjectPropertyName")
private var _HighQuality: ImageVector? = null
