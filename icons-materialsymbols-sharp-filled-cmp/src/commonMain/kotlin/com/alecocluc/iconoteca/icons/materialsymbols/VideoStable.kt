package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VideoStable: ImageVector
    get() {
        if (_VideoStable != null) {
            return _VideoStable!!
        }
        _VideoStable = ImageVector.Builder(
            name = "VideoStable",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(691f, 740f)
                lineTo(789f, 366f)
                lineTo(270f, 220f)
                lineTo(172f, 594f)
                lineTo(691f, 740f)
                close()
            }
        }.build()
        return _VideoStable!!
    }

@Suppress("ObjectPropertyName")
private var _VideoStable: ImageVector? = null
