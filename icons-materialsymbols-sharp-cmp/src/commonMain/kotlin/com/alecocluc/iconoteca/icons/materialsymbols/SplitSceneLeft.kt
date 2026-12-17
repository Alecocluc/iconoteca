package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitSceneLeft: ImageVector
    get() {
        if (_SplitSceneLeft != null) {
            return _SplitSceneLeft!!
        }
        _SplitSceneLeft = ImageVector.Builder(
            name = "SplitSceneLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 800f)
                lineTo(570f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(570f, 220f)
                lineTo(570f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 800f)
                lineTo(570f, 800f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 800f)
                lineTo(120f, 800f)
                lineTo(120f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(780f, 220f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                close()
            }
        }.build()
        return _SplitSceneLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SplitSceneLeft: ImageVector? = null
