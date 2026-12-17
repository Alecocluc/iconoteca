package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Resume: ImageVector
    get() {
        if (_Resume != null) {
            return _Resume!!
        }
        _Resume = ImageVector.Builder(
            name = "Resume",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 690f)
                lineTo(240f, 270f)
                quadTo(240f, 257f, 248.5f, 248.5f)
                quadTo(257f, 240f, 270f, 240f)
                quadTo(283f, 240f, 291.5f, 248.5f)
                quadTo(300f, 257f, 300f, 270f)
                lineTo(300f, 690f)
                quadTo(300f, 703f, 291.5f, 711.5f)
                quadTo(283f, 720f, 270f, 720f)
                quadTo(257f, 720f, 248.5f, 711.5f)
                quadTo(240f, 703f, 240f, 690f)
                close()
                moveTo(460f, 691f)
                quadTo(445f, 700f, 429.5f, 692f)
                quadTo(414f, 684f, 414f, 666f)
                lineTo(414f, 294f)
                quadTo(414f, 276f, 429.5f, 268f)
                quadTo(445f, 260f, 460f, 269f)
                lineTo(758f, 455f)
                quadTo(772f, 464f, 772f, 480f)
                quadTo(772f, 496f, 758f, 505f)
                lineTo(460f, 691f)
                close()
            }
        }.build()
        return _Resume!!
    }

@Suppress("ObjectPropertyName")
private var _Resume: ImageVector? = null
