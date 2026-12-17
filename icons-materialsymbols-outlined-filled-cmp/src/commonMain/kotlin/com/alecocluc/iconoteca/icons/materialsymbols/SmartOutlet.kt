package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SmartOutlet: ImageVector
    get() {
        if (_SmartOutlet != null) {
            return _SmartOutlet!!
        }
        _SmartOutlet = ImageVector.Builder(
            name = "SmartOutlet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 510f)
                lineTo(350f, 510f)
                lineTo(350f, 370f)
                lineTo(290f, 370f)
                lineTo(290f, 510f)
                close()
                moveTo(450f, 670f)
                lineTo(510f, 670f)
                lineTo(510f, 639.66f)
                quadTo(510f, 626f, 502f, 618f)
                quadTo(494f, 610f, 480f, 610f)
                quadTo(466f, 610f, 458f, 618.25f)
                quadTo(450f, 626.5f, 450f, 640f)
                lineTo(450f, 670f)
                close()
                moveTo(610f, 510f)
                lineTo(670f, 510f)
                lineTo(670f, 370f)
                lineTo(610f, 370f)
                lineTo(610f, 510f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
            }
        }.build()
        return _SmartOutlet!!
    }

@Suppress("ObjectPropertyName")
private var _SmartOutlet: ImageVector? = null
