package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ShoppingBag: ImageVector
    get() {
        if (_ShoppingBag != null) {
            return _ShoppingBag!!
        }
        _ShoppingBag = ImageVector.Builder(
            name = "ShoppingBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 240f)
                lineTo(330f, 240f)
                lineTo(330f, 230f)
                quadTo(330f, 167f, 373.5f, 123.5f)
                quadTo(417f, 80f, 480f, 80f)
                quadTo(543f, 80f, 586.5f, 123.5f)
                quadTo(630f, 167f, 630f, 230f)
                lineTo(630f, 240f)
                lineTo(800f, 240f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 300f)
                lineTo(630f, 300f)
                lineTo(630f, 420f)
                lineTo(570f, 420f)
                lineTo(570f, 300f)
                lineTo(390f, 300f)
                lineTo(390f, 420f)
                lineTo(330f, 420f)
                lineTo(330f, 300f)
                lineTo(220f, 300f)
                lineTo(220f, 820f)
                close()
                moveTo(390f, 240f)
                lineTo(570f, 240f)
                lineTo(570f, 230f)
                quadTo(570f, 192f, 544f, 166f)
                quadTo(518f, 140f, 480f, 140f)
                quadTo(442f, 140f, 416f, 166f)
                quadTo(390f, 192f, 390f, 230f)
                lineTo(390f, 240f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 300f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _ShoppingBag!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingBag: ImageVector? = null
