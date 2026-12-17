package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Terminal2: ImageVector
    get() {
        if (_Terminal2 != null) {
            return _Terminal2!!
        }
        _Terminal2 = ImageVector.Builder(
            name = "Terminal2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 800f)
                lineTo(500f, 740f)
                lineTo(800f, 740f)
                lineTo(800f, 800f)
                lineTo(500f, 800f)
                close()
                moveTo(203f, 612f)
                lineTo(161f, 570f)
                lineTo(344f, 386f)
                lineTo(161f, 202f)
                lineTo(203f, 160f)
                lineTo(429f, 386f)
                lineTo(203f, 612f)
                close()
            }
        }.build()
        return _Terminal2!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal2: ImageVector? = null
