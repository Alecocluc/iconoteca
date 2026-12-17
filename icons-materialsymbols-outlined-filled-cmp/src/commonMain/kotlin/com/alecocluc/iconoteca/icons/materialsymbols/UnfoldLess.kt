package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UnfoldLess: ImageVector
    get() {
        if (_UnfoldLess != null) {
            return _UnfoldLess!!
        }
        _UnfoldLess = ImageVector.Builder(
            name = "UnfoldLess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(343f, 800f)
                lineTo(300f, 757f)
                lineTo(480f, 577f)
                lineTo(660f, 757f)
                lineTo(617f, 800f)
                lineTo(480f, 663f)
                lineTo(343f, 800f)
                close()
                moveTo(480f, 383f)
                lineTo(300f, 203f)
                lineTo(343f, 160f)
                lineTo(480f, 297f)
                lineTo(617f, 160f)
                lineTo(660f, 203f)
                lineTo(480f, 383f)
                close()
            }
        }.build()
        return _UnfoldLess!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldLess: ImageVector? = null
