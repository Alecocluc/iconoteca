package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignSelfStretch: ImageVector
    get() {
        if (_AlignSelfStretch != null) {
            return _AlignSelfStretch!!
        }
        _AlignSelfStretch = ImageVector.Builder(
            name = "AlignSelfStretch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(80f, 140f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(430f, 690f)
                lineTo(430f, 250f)
                lineTo(530f, 250f)
                lineTo(530f, 690f)
                lineTo(430f, 690f)
                close()
            }
        }.build()
        return _AlignSelfStretch!!
    }

@Suppress("ObjectPropertyName")
private var _AlignSelfStretch: ImageVector? = null
