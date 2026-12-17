package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RearCamera: ImageVector
    get() {
        if (_RearCamera != null) {
            return _RearCamera!!
        }
        _RearCamera = ImageVector.Builder(
            name = "RearCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 626f)
                lineTo(376f, 480f)
                lineTo(230f, 334f)
                lineTo(188f, 376f)
                lineTo(262f, 450f)
                lineTo(80f, 450f)
                lineTo(80f, 510f)
                lineTo(262f, 510f)
                lineTo(188f, 584f)
                lineTo(230f, 626f)
                close()
                moveTo(686.5f, 301.32f)
                quadTo(695f, 292.65f, 695f, 279.82f)
                quadTo(695f, 267f, 686.32f, 258.5f)
                quadTo(677.65f, 250f, 664.82f, 250f)
                quadTo(652f, 250f, 643.5f, 258.68f)
                quadTo(635f, 267.35f, 635f, 280.18f)
                quadTo(635f, 293f, 643.68f, 301.5f)
                quadTo(652.35f, 310f, 665.18f, 310f)
                quadTo(678f, 310f, 686.5f, 301.32f)
                close()
                moveTo(510f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 780f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(450f, 780f)
                lineTo(450f, 180f)
                lineTo(450f, 780f)
                close()
            }
        }.build()
        return _RearCamera!!
    }

@Suppress("ObjectPropertyName")
private var _RearCamera: ImageVector? = null
