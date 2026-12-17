package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HorizontalRule: ImageVector
    get() {
        if (_HorizontalRule != null) {
            return _HorizontalRule!!
        }
        _HorizontalRule = ImageVector.Builder(
            name = "HorizontalRule",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 510f)
                quadTo(177.25f, 510f, 168.63f, 501.32f)
                quadTo(160f, 492.65f, 160f, 479.82f)
                quadTo(160f, 467f, 168.63f, 458.5f)
                quadTo(177.25f, 450f, 190f, 450f)
                lineTo(770f, 450f)
                quadTo(782.75f, 450f, 791.38f, 458.68f)
                quadTo(800f, 467.35f, 800f, 480.18f)
                quadTo(800f, 493f, 791.38f, 501.5f)
                quadTo(782.75f, 510f, 770f, 510f)
                lineTo(190f, 510f)
                close()
            }
        }.build()
        return _HorizontalRule!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalRule: ImageVector? = null
