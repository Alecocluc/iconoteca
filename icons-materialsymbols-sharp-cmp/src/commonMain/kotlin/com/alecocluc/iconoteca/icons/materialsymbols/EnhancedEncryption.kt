package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EnhancedEncryption: ImageVector
    get() {
        if (_EnhancedEncryption != null) {
            return _EnhancedEncryption!!
        }
        _EnhancedEncryption = ImageVector.Builder(
            name = "EnhancedEncryption",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 628f)
                lineTo(450f, 763f)
                lineTo(510f, 763f)
                lineTo(510f, 628f)
                lineTo(645f, 628f)
                lineTo(645f, 568f)
                lineTo(510f, 568f)
                lineTo(510f, 433f)
                lineTo(450f, 433f)
                lineTo(450f, 568f)
                lineTo(315f, 568f)
                lineTo(315f, 628f)
                lineTo(450f, 628f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 326f)
                lineTo(290f, 326f)
                lineTo(290f, 230f)
                quadTo(290f, 151.15f, 345.61f, 95.58f)
                quadTo(401.21f, 40f, 480.11f, 40f)
                quadTo(559f, 40f, 614.5f, 95.58f)
                quadTo(670f, 151.15f, 670f, 230f)
                lineTo(670f, 326f)
                lineTo(800f, 326f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 386f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                close()
                moveTo(350f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 230f)
                quadTo(610f, 175.83f, 572.12f, 137.92f)
                quadTo(534.24f, 100f, 480.12f, 100f)
                quadTo(426f, 100f, 388f, 137.92f)
                quadTo(350f, 175.83f, 350f, 230f)
                lineTo(350f, 326f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _EnhancedEncryption!!
    }

@Suppress("ObjectPropertyName")
private var _EnhancedEncryption: ImageVector? = null
