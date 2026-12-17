package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Equal: ImageVector
    get() {
        if (_Equal != null) {
            return _Equal!!
        }
        _Equal = ImageVector.Builder(
            name = "Equal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 670f)
                lineTo(160f, 570f)
                lineTo(800f, 570f)
                lineTo(800f, 670f)
                lineTo(160f, 670f)
                close()
                moveTo(160f, 390f)
                lineTo(160f, 290f)
                lineTo(800f, 290f)
                lineTo(800f, 390f)
                lineTo(160f, 390f)
                close()
            }
        }.build()
        return _Equal!!
    }

@Suppress("ObjectPropertyName")
private var _Equal: ImageVector? = null
