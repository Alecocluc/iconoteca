package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitScene: ImageVector
    get() {
        if (_SplitScene != null) {
            return _SplitScene!!
        }
        _SplitScene = ImageVector.Builder(
            name = "SplitScene",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(390f, 160f)
                lineTo(390f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                lineTo(390f, 740f)
                lineTo(390f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 800f)
                lineTo(510f, 800f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(510f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 740f)
                close()
                moveTo(180f, 740f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                close()
                moveTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(780f, 740f)
                close()
            }
        }.build()
        return _SplitScene!!
    }

@Suppress("ObjectPropertyName")
private var _SplitScene: ImageVector? = null
