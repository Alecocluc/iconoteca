package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Resume: ImageVector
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
                lineTo(758f, 505f)
                quadTo(765f, 500f, 768.5f, 494f)
                quadTo(772f, 488f, 772f, 480f)
                quadTo(772f, 472f, 768.5f, 466f)
                quadTo(765f, 460f, 758f, 455f)
                lineTo(460f, 269f)
                quadTo(456f, 267f, 452f, 265.5f)
                quadTo(448f, 264f, 444f, 264f)
                quadTo(432f, 264f, 423f, 272f)
                quadTo(414f, 280f, 414f, 294f)
                lineTo(414f, 666f)
                quadTo(414f, 680f, 423f, 688f)
                quadTo(432f, 696f, 444f, 696f)
                quadTo(448f, 696f, 452f, 694.5f)
                quadTo(456f, 693f, 460f, 691f)
                close()
                moveTo(474f, 605f)
                lineTo(474f, 355f)
                lineTo(675f, 480f)
                lineTo(474f, 605f)
                close()
                moveTo(474f, 480f)
                close()
            }
        }.build()
        return _Resume!!
    }

@Suppress("ObjectPropertyName")
private var _Resume: ImageVector? = null
