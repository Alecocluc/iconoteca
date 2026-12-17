package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Kitchen: ImageVector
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
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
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
