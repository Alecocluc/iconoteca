package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Movie: ImageVector
    get() {
        if (_Movie != null) {
            return _Movie!!
        }
        _Movie = ImageVector.Builder(
            name = "Movie",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 160f)
                lineTo(198f, 279f)
                quadTo(206f, 294f, 220f, 303f)
                quadTo(234f, 312f, 251f, 312f)
                quadTo(283f, 312f, 300f, 284.5f)
                quadTo(317f, 257f, 303f, 228f)
                lineTo(270f, 160f)
                lineTo(359f, 160f)
                lineTo(417f, 279f)
                quadTo(425f, 294f, 439f, 303f)
                quadTo(453f, 312f, 470f, 312f)
                quadTo(502f, 312f, 519f, 284.5f)
                quadTo(536f, 257f, 522f, 228f)
                lineTo(489f, 160f)
                lineTo(578f, 160f)
                lineTo(636f, 279f)
                quadTo(644f, 294f, 658f, 303f)
                quadTo(672f, 312f, 689f, 312f)
                quadTo(721f, 312f, 738f, 284.5f)
                quadTo(755f, 257f, 741f, 228f)
                lineTo(708f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                close()
            }
        }.build()
        return _Movie!!
    }

@Suppress("ObjectPropertyName")
private var _Movie: ImageVector? = null
