package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Kitchen: ImageVector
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
                moveTo(317.5f, 301.37f)
                quadTo(309f, 292.75f, 309f, 280f)
                lineTo(309f, 222f)
                quadTo(309f, 209.25f, 317.68f, 200.62f)
                quadTo(326.35f, 192f, 339.18f, 192f)
                quadTo(352f, 192f, 360.5f, 200.62f)
                quadTo(369f, 209.25f, 369f, 222f)
                lineTo(369f, 280f)
                quadTo(369f, 292.75f, 360.32f, 301.37f)
                quadTo(351.65f, 310f, 338.82f, 310f)
                quadTo(326f, 310f, 317.5f, 301.37f)
                close()
                moveTo(317.5f, 662.37f)
                quadTo(309f, 653.75f, 309f, 641f)
                lineTo(309f, 505f)
                quadTo(309f, 492.25f, 317.68f, 483.62f)
                quadTo(326.35f, 475f, 339.18f, 475f)
                quadTo(352f, 475f, 360.5f, 483.62f)
                quadTo(369f, 492.25f, 369f, 505f)
                lineTo(369f, 641f)
                quadTo(369f, 653.75f, 360.32f, 662.37f)
                quadTo(351.65f, 671f, 338.82f, 671f)
                quadTo(326f, 671f, 317.5f, 662.37f)
                close()
                moveTo(220f, 880f)
                quadTo(195.25f, 880f, 177.63f, 862.37f)
                quadTo(160f, 844.75f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 115.25f, 177.63f, 97.62f)
                quadTo(195.25f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764.75f, 80f, 782.38f, 97.62f)
                quadTo(800f, 115.25f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844.75f, 782.38f, 862.37f)
                quadTo(764.75f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 422f)
                lineTo(220f, 422f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 362f)
                lineTo(740f, 362f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 362f)
                close()
            }
        }.build()
        return _Kitchen!!
    }

@Suppress("ObjectPropertyName")
private var _Kitchen: ImageVector? = null
