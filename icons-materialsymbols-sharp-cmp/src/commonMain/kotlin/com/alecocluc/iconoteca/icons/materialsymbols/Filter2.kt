package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Filter2: ImageVector
    get() {
        if (_Filter2 != null) {
            return _Filter2!!
        }
        _Filter2 = ImageVector.Builder(
            name = "Filter2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428f, 622f)
                lineTo(658f, 622f)
                lineTo(658f, 562f)
                lineTo(488f, 562f)
                lineTo(488f, 450f)
                lineTo(658f, 450f)
                lineTo(658f, 217f)
                lineTo(428f, 217f)
                lineTo(428f, 277f)
                lineTo(598f, 277f)
                lineTo(598f, 390f)
                lineTo(428f, 390f)
                lineTo(428f, 622f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(260f, 700f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
            }
        }.build()
        return _Filter2!!
    }

@Suppress("ObjectPropertyName")
private var _Filter2: ImageVector? = null
