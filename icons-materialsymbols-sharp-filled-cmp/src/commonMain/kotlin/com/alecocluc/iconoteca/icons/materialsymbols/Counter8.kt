package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Counter8: ImageVector
    get() {
        if (_Counter8 != null) {
            return _Counter8!!
        }
        _Counter8 = ImageVector.Builder(
            name = "Counter8",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(365f, 693f)
                lineTo(595f, 693f)
                lineTo(595f, 509f)
                lineTo(565f, 479f)
                lineTo(595f, 449f)
                lineTo(595f, 266f)
                lineTo(365f, 266f)
                lineTo(365f, 449f)
                lineTo(395f, 479f)
                lineTo(365f, 509f)
                lineTo(365f, 693f)
                close()
                moveTo(425f, 449f)
                lineTo(425f, 326f)
                lineTo(535f, 326f)
                lineTo(535f, 449f)
                lineTo(425f, 449f)
                close()
                moveTo(425f, 633f)
                lineTo(425f, 509f)
                lineTo(535f, 509f)
                lineTo(535f, 633f)
                lineTo(425f, 633f)
                close()
            }
        }.build()
        return _Counter8!!
    }

@Suppress("ObjectPropertyName")
private var _Counter8: ImageVector? = null
