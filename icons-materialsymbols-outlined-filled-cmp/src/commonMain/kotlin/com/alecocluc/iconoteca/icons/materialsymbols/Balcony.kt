package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Balcony: ImageVector
    get() {
        if (_Balcony != null) {
            return _Balcony!!
        }
        _Balcony = ImageVector.Builder(
            name = "Balcony",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 460f)
                lineTo(330f, 400f)
                lineTo(390f, 400f)
                lineTo(390f, 460f)
                lineTo(330f, 460f)
                close()
                moveTo(570f, 460f)
                lineTo(570f, 400f)
                lineTo(630f, 400f)
                lineTo(630f, 460f)
                lineTo(570f, 460f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 560f)
                lineTo(160f, 560f)
                lineTo(160f, 400f)
                quadTo(160f, 334f, 185f, 275.5f)
                quadTo(210f, 217f, 253.5f, 173.5f)
                quadTo(297f, 130f, 355.5f, 105f)
                quadTo(414f, 80f, 480f, 80f)
                quadTo(546f, 80f, 604.5f, 105f)
                quadTo(663f, 130f, 706.5f, 173.5f)
                quadTo(750f, 217f, 775f, 275.5f)
                quadTo(800f, 334f, 800f, 400f)
                lineTo(800f, 560f)
                lineTo(840f, 560f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(285f, 820f)
                lineTo(285f, 620f)
                lineTo(180f, 620f)
                lineTo(180f, 820f)
                close()
                moveTo(345f, 820f)
                lineTo(450f, 820f)
                lineTo(450f, 620f)
                lineTo(345f, 620f)
                lineTo(345f, 820f)
                close()
                moveTo(220f, 560f)
                lineTo(450f, 560f)
                lineTo(450f, 142f)
                quadTo(351f, 154f, 285.5f, 227f)
                quadTo(220f, 300f, 220f, 400f)
                lineTo(220f, 560f)
                close()
                moveTo(510f, 560f)
                lineTo(740f, 560f)
                lineTo(740f, 400f)
                quadTo(740f, 300f, 674.5f, 227f)
                quadTo(609f, 154f, 510f, 142f)
                lineTo(510f, 560f)
                close()
                moveTo(510f, 820f)
                lineTo(615f, 820f)
                lineTo(615f, 620f)
                lineTo(510f, 620f)
                lineTo(510f, 820f)
                close()
                moveTo(675f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 620f)
                lineTo(675f, 620f)
                lineTo(675f, 820f)
                close()
            }
        }.build()
        return _Balcony!!
    }

@Suppress("ObjectPropertyName")
private var _Balcony: ImageVector? = null
