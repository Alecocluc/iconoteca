package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignJustifyStretch: ImageVector
    get() {
        if (_AlignJustifyStretch != null) {
            return _AlignJustifyStretch!!
        }
        _AlignJustifyStretch = ImageVector.Builder(
            name = "AlignJustifyStretch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 880f)
                lineTo(820f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 880f)
                lineTo(820f, 880f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(140f, 80f)
                lineTo(140f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(510f, 390f)
                lineTo(510f, 290f)
                lineTo(710f, 290f)
                lineTo(710f, 390f)
                lineTo(510f, 390f)
                close()
                moveTo(250f, 390f)
                lineTo(250f, 290f)
                lineTo(450f, 290f)
                lineTo(450f, 390f)
                lineTo(250f, 390f)
                close()
                moveTo(510f, 670f)
                lineTo(510f, 570f)
                lineTo(710f, 570f)
                lineTo(710f, 670f)
                lineTo(510f, 670f)
                close()
                moveTo(250f, 670f)
                lineTo(250f, 570f)
                lineTo(450f, 570f)
                lineTo(450f, 670f)
                lineTo(250f, 670f)
                close()
            }
        }.build()
        return _AlignJustifyStretch!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifyStretch: ImageVector? = null
