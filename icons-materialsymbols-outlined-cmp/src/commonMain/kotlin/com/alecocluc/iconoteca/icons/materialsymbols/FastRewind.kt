package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FastRewind: ImageVector
    get() {
        if (_FastRewind != null) {
            return _FastRewind!!
        }
        _FastRewind = ImageVector.Builder(
            name = "FastRewind",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(854f, 720f)
                lineTo(508f, 480f)
                lineTo(854f, 240f)
                lineTo(854f, 720f)
                close()
                moveTo(452f, 720f)
                lineTo(106f, 480f)
                lineTo(452f, 240f)
                lineTo(452f, 720f)
                close()
                moveTo(392f, 480f)
                close()
                moveTo(794f, 480f)
                close()
                moveTo(392f, 605f)
                lineTo(392f, 355f)
                lineTo(211f, 480f)
                lineTo(392f, 605f)
                close()
                moveTo(794f, 605f)
                lineTo(794f, 355f)
                lineTo(613f, 480f)
                lineTo(794f, 605f)
                close()
            }
        }.build()
        return _FastRewind!!
    }

@Suppress("ObjectPropertyName")
private var _FastRewind: ImageVector? = null
