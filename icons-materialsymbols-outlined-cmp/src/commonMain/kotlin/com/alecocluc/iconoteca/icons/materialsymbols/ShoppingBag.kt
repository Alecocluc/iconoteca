package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShoppingBag: ImageVector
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
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 300f)
                quadTo(160f, 276f, 178f, 258f)
                quadTo(196f, 240f, 220f, 240f)
                lineTo(330f, 240f)
                lineTo(330f, 230f)
                quadTo(330f, 167f, 373.5f, 123.5f)
                quadTo(417f, 80f, 480f, 80f)
                quadTo(543f, 80f, 586.5f, 123.5f)
                quadTo(630f, 167f, 630f, 230f)
                lineTo(630f, 240f)
                lineTo(740f, 240f)
                quadTo(764f, 240f, 782f, 258f)
                quadTo(800f, 276f, 800f, 300f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 300f)
                lineTo(630f, 300f)
                lineTo(630f, 390f)
                quadTo(630f, 402.75f, 621.32f, 411.37f)
                quadTo(612.65f, 420f, 599.82f, 420f)
                quadTo(587f, 420f, 578.5f, 411.37f)
                quadTo(570f, 402.75f, 570f, 390f)
                lineTo(570f, 300f)
                lineTo(390f, 300f)
                lineTo(390f, 390f)
                quadTo(390f, 402.75f, 381.32f, 411.37f)
                quadTo(372.65f, 420f, 359.82f, 420f)
                quadTo(347f, 420f, 338.5f, 411.37f)
                quadTo(330f, 402.75f, 330f, 390f)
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
