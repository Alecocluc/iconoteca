package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignStretch: ImageVector
    get() {
        if (_AlignStretch != null) {
            return _AlignStretch!!
        }
        _AlignStretch = ImageVector.Builder(
            name = "AlignStretch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 390f)
                lineTo(290f, 140f)
                lineTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(670f, 140f)
                lineTo(670f, 390f)
                lineTo(290f, 390f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(290f, 820f)
                lineTo(290f, 570f)
                lineTo(670f, 570f)
                lineTo(670f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _AlignStretch!!
    }

@Suppress("ObjectPropertyName")
private var _AlignStretch: ImageVector? = null
