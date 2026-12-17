package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FullscreenExit: ImageVector
    get() {
        if (_FullscreenExit != null) {
            return _FullscreenExit!!
        }
        _FullscreenExit = ImageVector.Builder(
            name = "FullscreenExit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(253f, 840f)
                lineTo(253f, 707f)
                lineTo(120f, 707f)
                lineTo(120f, 647f)
                lineTo(313f, 647f)
                lineTo(313f, 840f)
                lineTo(253f, 840f)
                close()
                moveTo(647f, 840f)
                lineTo(647f, 647f)
                lineTo(840f, 647f)
                lineTo(840f, 707f)
                lineTo(707f, 707f)
                lineTo(707f, 840f)
                lineTo(647f, 840f)
                close()
                moveTo(120f, 313f)
                lineTo(120f, 253f)
                lineTo(253f, 253f)
                lineTo(253f, 120f)
                lineTo(313f, 120f)
                lineTo(313f, 313f)
                lineTo(120f, 313f)
                close()
                moveTo(647f, 313f)
                lineTo(647f, 120f)
                lineTo(707f, 120f)
                lineTo(707f, 253f)
                lineTo(840f, 253f)
                lineTo(840f, 313f)
                lineTo(647f, 313f)
                close()
            }
        }.build()
        return _FullscreenExit!!
    }

@Suppress("ObjectPropertyName")
private var _FullscreenExit: ImageVector? = null
