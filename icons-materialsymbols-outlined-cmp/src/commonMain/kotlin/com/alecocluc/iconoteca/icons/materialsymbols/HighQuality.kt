package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HighQuality: ImageVector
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
                lineTo(686f, 603f)
                quadTo(700.45f, 603f, 710.22f, 593.51f)
                quadTo(720f, 584.02f, 720f, 570f)
                lineTo(720f, 391f)
                quadTo(720f, 376.55f, 710.22f, 366.78f)
                quadTo(700.45f, 357f, 686f, 357f)
                lineTo(560f, 357f)
                quadTo(546f, 357f, 533f, 366.78f)
                quadTo(520f, 376.55f, 520f, 391f)
                lineTo(520f, 570f)
                quadTo(520f, 584.02f, 533f, 593.51f)
                quadTo(546f, 603f, 560f, 603f)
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
        return _HighQuality!!
    }

@Suppress("ObjectPropertyName")
private var _HighQuality: ImageVector? = null
