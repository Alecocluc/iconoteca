package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TextureAdd: ImageVector
    get() {
        if (_TextureAdd != null) {
            return _TextureAdd!!
        }
        _TextureAdd = ImageVector.Builder(
            name = "TextureAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(161f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 795f)
                lineTo(798f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 164f)
                lineTo(161f, 840f)
                close()
                moveTo(120f, 562f)
                lineTo(120f, 476f)
                lineTo(476f, 120f)
                lineTo(562f, 120f)
                lineTo(120f, 562f)
                close()
                moveTo(120f, 242f)
                lineTo(120f, 120f)
                lineTo(242f, 120f)
                lineTo(120f, 242f)
                close()
                moveTo(840f, 398f)
                lineTo(840f, 484f)
                lineTo(817f, 507f)
                quadTo(800f, 500f, 782.5f, 496.5f)
                quadTo(765f, 493f, 747f, 491f)
                lineTo(840f, 398f)
                close()
                moveTo(398f, 840f)
                lineTo(500f, 738f)
                quadTo(501.54f, 756.09f, 505.77f, 773.04f)
                quadTo(510f, 790f, 517f, 807f)
                lineTo(484f, 840f)
                lineTo(398f, 840f)
                close()
                moveTo(700f, 750f)
                lineTo(580f, 750f)
                lineTo(580f, 690f)
                lineTo(700f, 690f)
                lineTo(700f, 570f)
                lineTo(760f, 570f)
                lineTo(760f, 690f)
                lineTo(880f, 690f)
                lineTo(880f, 750f)
                lineTo(760f, 750f)
                lineTo(760f, 870f)
                lineTo(700f, 870f)
                lineTo(700f, 750f)
                close()
            }
        }.build()
        return _TextureAdd!!
    }

@Suppress("ObjectPropertyName")
private var _TextureAdd: ImageVector? = null
