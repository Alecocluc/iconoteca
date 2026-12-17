package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Bed: ImageVector
    get() {
        if (_Bed != null) {
            return _Bed!!
        }
        _Bed = ImageVector.Builder(
            name = "Bed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 405f)
                lineTo(120f, 405f)
                lineTo(120f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 405f)
                lineTo(880f, 405f)
                lineTo(880f, 760f)
                lineTo(820f, 760f)
                lineTo(820f, 680f)
                lineTo(140f, 680f)
                lineTo(140f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(510f, 405f)
                lineTo(780f, 405f)
                lineTo(780f, 260f)
                lineTo(510f, 260f)
                lineTo(510f, 405f)
                close()
                moveTo(180f, 405f)
                lineTo(450f, 405f)
                lineTo(450f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 405f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 465f)
                lineTo(140f, 465f)
                lineTo(140f, 620f)
                close()
                moveTo(820f, 620f)
                lineTo(140f, 620f)
                lineTo(820f, 620f)
                close()
            }
        }.build()
        return _Bed!!
    }

@Suppress("ObjectPropertyName")
private var _Bed: ImageVector? = null
