package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitScene2: ImageVector
    get() {
        if (_SplitScene2 != null) {
            return _SplitScene2!!
        }
        _SplitScene2 = ImageVector.Builder(
            name = "SplitScene2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 570f)
                lineTo(220f, 570f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 570f)
                lineTo(800f, 570f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(160f, 450f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(220f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 450f)
                close()
                moveTo(740f, 780f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                close()
                moveTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(740f, 180f)
                close()
            }
        }.build()
        return _SplitScene2!!
    }

@Suppress("ObjectPropertyName")
private var _SplitScene2: ImageVector? = null
