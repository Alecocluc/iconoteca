package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AdOff: ImageVector
    get() {
        if (_AdOff != null) {
            return _AdOff!!
        }
        _AdOff = ImageVector.Builder(
            name = "AdOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(815f, 904f)
                lineTo(751f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 209f)
                lineTo(66f, 155f)
                lineTo(109f, 112f)
                lineTo(858f, 861f)
                lineTo(815f, 904f)
                close()
                moveTo(180f, 780f)
                lineTo(691f, 780f)
                lineTo(180f, 268f)
                lineTo(180f, 780f)
                close()
                moveTo(840f, 758f)
                lineTo(780f, 698f)
                lineTo(780f, 277f)
                lineTo(359f, 277f)
                lineTo(202f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 758f)
                close()
            }
        }.build()
        return _AdOff!!
    }

@Suppress("ObjectPropertyName")
private var _AdOff: ImageVector? = null
