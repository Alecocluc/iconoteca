package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.FormatListNumbered: ImageVector
    get() {
        if (_FormatListNumbered != null) {
            return _FormatListNumbered!!
        }
        _FormatListNumbered = ImageVector.Builder(
            name = "FormatListNumbered",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 820f)
                lineTo(220f, 820f)
                lineTo(220f, 790f)
                lineTo(160f, 790f)
                lineTo(160f, 730f)
                lineTo(220f, 730f)
                lineTo(220f, 700f)
                lineTo(120f, 700f)
                lineTo(120f, 640f)
                lineTo(280f, 640f)
                lineTo(280f, 730f)
                lineTo(240f, 760f)
                lineTo(280f, 790f)
                lineTo(280f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 450f)
                lineTo(220f, 450f)
                lineTo(220f, 420f)
                lineTo(120f, 420f)
                lineTo(120f, 360f)
                lineTo(280f, 360f)
                lineTo(280f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 540f)
                lineTo(280f, 540f)
                lineTo(280f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(180f, 320f)
                lineTo(180f, 140f)
                lineTo(120f, 140f)
                lineTo(120f, 80f)
                lineTo(240f, 80f)
                lineTo(240f, 320f)
                lineTo(180f, 320f)
                close()
                moveTo(369f, 751f)
                lineTo(369f, 691f)
                lineTo(840f, 691f)
                lineTo(840f, 751f)
                lineTo(369f, 751f)
                close()
                moveTo(369f, 508f)
                lineTo(369f, 448f)
                lineTo(840f, 448f)
                lineTo(840f, 508f)
                lineTo(369f, 508f)
                close()
                moveTo(369f, 265f)
                lineTo(369f, 205f)
                lineTo(840f, 205f)
                lineTo(840f, 265f)
                lineTo(369f, 265f)
                close()
            }
        }.build()
        return _FormatListNumbered!!
    }

@Suppress("ObjectPropertyName")
private var _FormatListNumbered: ImageVector? = null
