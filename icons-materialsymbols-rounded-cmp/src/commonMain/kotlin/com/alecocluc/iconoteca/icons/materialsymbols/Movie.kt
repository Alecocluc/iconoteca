package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Movie: ImageVector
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
                quadTo(205.73f, 294.4f, 220.08f, 303.2f)
                quadTo(234.44f, 312f, 251f, 312f)
                quadTo(283.5f, 312f, 300.25f, 284.54f)
                quadTo(317f, 257.08f, 303f, 228f)
                lineTo(270f, 160f)
                lineTo(359f, 160f)
                lineTo(417f, 279f)
                quadTo(424.73f, 294.4f, 439.08f, 303.2f)
                quadTo(453.44f, 312f, 470f, 312f)
                quadTo(502.5f, 312f, 519.25f, 284.54f)
                quadTo(536f, 257.08f, 522f, 228f)
                lineTo(489f, 160f)
                lineTo(578f, 160f)
                lineTo(636f, 279f)
                quadTo(643.73f, 294.4f, 658.08f, 303.2f)
                quadTo(672.44f, 312f, 689f, 312f)
                quadTo(721.5f, 312f, 738.25f, 284.54f)
                quadTo(755f, 257.08f, 741f, 228f)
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
                moveTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 372f)
                lineTo(140f, 372f)
                close()
                moveTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(140f, 372f)
                close()
            }
        }.build()
        return _Movie!!
    }

@Suppress("ObjectPropertyName")
private var _Movie: ImageVector? = null
