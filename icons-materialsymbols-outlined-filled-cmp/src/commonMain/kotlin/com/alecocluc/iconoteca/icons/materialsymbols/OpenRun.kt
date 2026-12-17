package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OpenRun: ImageVector
    get() {
        if (_OpenRun != null) {
            return _OpenRun!!
        }
        _OpenRun = ImageVector.Builder(
            name = "OpenRun",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 795f)
                lineTo(568f, 707f)
                lineTo(611f, 749f)
                lineTo(480f, 880f)
                lineTo(349f, 749f)
                lineTo(392f, 707f)
                lineTo(480f, 795f)
                close()
                moveTo(165f, 480f)
                lineTo(253f, 568f)
                lineTo(211f, 611f)
                lineTo(80f, 480f)
                lineTo(211f, 349f)
                lineTo(253f, 392f)
                lineTo(165f, 480f)
                close()
                moveTo(795f, 480f)
                lineTo(707f, 392f)
                lineTo(749f, 349f)
                lineTo(880f, 480f)
                lineTo(749f, 611f)
                lineTo(707f, 568f)
                lineTo(795f, 480f)
                close()
                moveTo(480f, 165f)
                lineTo(392f, 253f)
                lineTo(349f, 211f)
                lineTo(480f, 80f)
                lineTo(611f, 211f)
                lineTo(568f, 253f)
                lineTo(480f, 165f)
                close()
            }
        }.build()
        return _OpenRun!!
    }

@Suppress("ObjectPropertyName")
private var _OpenRun: ImageVector? = null
