package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShortText: ImageVector
    get() {
        if (_ShortText != null) {
            return _ShortText!!
        }
        _ShortText = ImageVector.Builder(
            name = "ShortText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 570f)
                lineTo(160f, 510f)
                lineTo(549f, 510f)
                lineTo(549f, 570f)
                lineTo(160f, 570f)
                close()
                moveTo(160f, 450f)
                lineTo(160f, 390f)
                lineTo(800f, 390f)
                lineTo(800f, 450f)
                lineTo(160f, 450f)
                close()
            }
        }.build()
        return _ShortText!!
    }

@Suppress("ObjectPropertyName")
private var _ShortText: ImageVector? = null
