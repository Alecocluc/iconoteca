package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RearCamera: ImageVector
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
                moveTo(686.5f, 301.5f)
                quadTo(695f, 293f, 695f, 280f)
                quadTo(695f, 267f, 686.5f, 258.5f)
                quadTo(678f, 250f, 665f, 250f)
                quadTo(652f, 250f, 643.5f, 258.5f)
                quadTo(635f, 267f, 635f, 280f)
                quadTo(635f, 293f, 643.5f, 301.5f)
                quadTo(652f, 310f, 665f, 310f)
                quadTo(678f, 310f, 686.5f, 301.5f)
                close()
                moveTo(510f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 780f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 510f)
                lineTo(262f, 510f)
                lineTo(188f, 584f)
                lineTo(230f, 626f)
                lineTo(376f, 480f)
                lineTo(230f, 334f)
                lineTo(188f, 376f)
                lineTo(262f, 450f)
                lineTo(80f, 450f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _RearCamera!!
    }

@Suppress("ObjectPropertyName")
private var _RearCamera: ImageVector? = null
