package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Kitchen: ImageVector
    get() {
        if (_Kitchen != null) {
            return _Kitchen!!
        }
        _Kitchen = ImageVector.Builder(
            name = "Kitchen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360.5f, 301.37f)
                quadTo(369f, 292.75f, 369f, 280f)
                lineTo(369f, 222f)
                quadTo(369f, 209.25f, 360.32f, 200.62f)
                quadTo(351.65f, 192f, 338.82f, 192f)
                quadTo(326f, 192f, 317.5f, 200.62f)
                quadTo(309f, 209.25f, 309f, 222f)
                lineTo(309f, 280f)
                quadTo(309f, 292.75f, 317.68f, 301.37f)
                quadTo(326.35f, 310f, 339.18f, 310f)
                quadTo(352f, 310f, 360.5f, 301.37f)
                close()
                moveTo(360.5f, 662.37f)
                quadTo(369f, 653.75f, 369f, 641f)
                lineTo(369f, 505f)
                quadTo(369f, 492.25f, 360.32f, 483.62f)
                quadTo(351.65f, 475f, 338.82f, 475f)
                quadTo(326f, 475f, 317.5f, 483.62f)
                quadTo(309f, 492.25f, 309f, 505f)
                lineTo(309f, 641f)
                quadTo(309f, 653.75f, 317.68f, 662.37f)
                quadTo(326.35f, 671f, 339.18f, 671f)
                quadTo(352f, 671f, 360.5f, 662.37f)
                close()
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 422f)
                lineTo(800f, 422f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(160f, 362f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764.75f, 80f, 782.38f, 97.62f)
                quadTo(800f, 115.25f, 800f, 140f)
                lineTo(800f, 362f)
                lineTo(160f, 362f)
                close()
            }
        }.build()
        return _Kitchen!!
    }

@Suppress("ObjectPropertyName")
private var _Kitchen: ImageVector? = null
