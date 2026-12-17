package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EditOff: ImageVector
    get() {
        if (_EditOff != null) {
            return _EditOff!!
        }
        _EditOff = ImageVector.Builder(
            name = "EditOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(584f, 505f)
                lineTo(456f, 377f)
                lineTo(737f, 96f)
                lineTo(865f, 224f)
                lineTo(584f, 505f)
                close()
                moveTo(817f, 905f)
                lineTo(500f, 589f)
                lineTo(249f, 840f)
                lineTo(121f, 840f)
                lineTo(121f, 712f)
                lineTo(372f, 461f)
                lineTo(55f, 143f)
                lineTo(97f, 101f)
                lineTo(859f, 863f)
                lineTo(817f, 905f)
                close()
                moveTo(739f, 263f)
                lineTo(779f, 223f)
                lineTo(738f, 182f)
                lineTo(698f, 222f)
                lineTo(739f, 263f)
                close()
            }
        }.build()
        return _EditOff!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff: ImageVector? = null
