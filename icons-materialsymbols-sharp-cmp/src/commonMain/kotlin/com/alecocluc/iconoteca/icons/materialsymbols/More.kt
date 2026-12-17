package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.More: ImageVector
    get() {
        if (_More != null) {
            return _More!!
        }
        _More = ImageVector.Builder(
            name = "More",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320.3f, 800f)
                lineTo(80f, 480f)
                lineTo(319f, 160f)
                lineTo(881f, 160f)
                lineTo(881f, 800f)
                lineTo(320.3f, 800f)
                close()
                moveTo(155f, 480f)
                lineTo(350f, 740f)
                lineTo(821f, 740f)
                lineTo(821f, 220f)
                lineTo(350f, 220f)
                lineTo(155f, 480f)
                close()
                moveTo(488f, 480f)
                close()
                moveTo(354f, 521f)
                lineTo(436f, 521f)
                lineTo(436f, 439f)
                lineTo(354f, 439f)
                lineTo(354f, 521f)
                close()
                moveTo(506f, 521f)
                lineTo(588f, 521f)
                lineTo(588f, 439f)
                lineTo(506f, 439f)
                lineTo(506f, 521f)
                close()
                moveTo(658f, 521f)
                lineTo(740f, 521f)
                lineTo(740f, 439f)
                lineTo(658f, 439f)
                lineTo(658f, 521f)
                close()
            }
        }.build()
        return _More!!
    }

@Suppress("ObjectPropertyName")
private var _More: ImageVector? = null
