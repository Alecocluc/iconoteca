package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Kitchen: ImageVector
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
                moveTo(309f, 310f)
                lineTo(309f, 192f)
                lineTo(369f, 192f)
                lineTo(369f, 310f)
                lineTo(309f, 310f)
                close()
                moveTo(309f, 671f)
                lineTo(309f, 475f)
                lineTo(369f, 475f)
                lineTo(369f, 671f)
                lineTo(309f, 671f)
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
