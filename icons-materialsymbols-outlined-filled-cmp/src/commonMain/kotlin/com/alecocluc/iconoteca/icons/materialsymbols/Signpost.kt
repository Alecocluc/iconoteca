package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Signpost: ImageVector
    get() {
        if (_Signpost != null) {
            return _Signpost!!
        }
        _Signpost = ImageVector.Builder(
            name = "Signpost",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 690f)
                lineTo(230f, 690f)
                lineTo(120f, 580f)
                lineTo(230f, 470f)
                lineTo(450f, 470f)
                lineTo(450f, 380f)
                lineTo(160f, 380f)
                lineTo(160f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 160f)
                lineTo(730f, 160f)
                lineTo(840f, 270f)
                lineTo(730f, 380f)
                lineTo(510f, 380f)
                lineTo(510f, 470f)
                lineTo(800f, 470f)
                lineTo(800f, 690f)
                lineTo(510f, 690f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
            }
        }.build()
        return _Signpost!!
    }

@Suppress("ObjectPropertyName")
private var _Signpost: ImageVector? = null
