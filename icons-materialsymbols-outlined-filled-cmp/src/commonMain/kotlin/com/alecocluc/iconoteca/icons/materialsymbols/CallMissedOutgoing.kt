package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CallMissedOutgoing: ImageVector
    get() {
        if (_CallMissedOutgoing != null) {
            return _CallMissedOutgoing!!
        }
        _CallMissedOutgoing = ImageVector.Builder(
            name = "CallMissedOutgoing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(475f, 694f)
                lineTo(119f, 338f)
                lineTo(161f, 295f)
                lineTo(475f, 609f)
                lineTo(741f, 343f)
                lineTo(529f, 343f)
                lineTo(529f, 283f)
                lineTo(840f, 283f)
                lineTo(840f, 601f)
                lineTo(780f, 601f)
                lineTo(780f, 389f)
                lineTo(475f, 694f)
                close()
            }
        }.build()
        return _CallMissedOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissedOutgoing: ImageVector? = null
