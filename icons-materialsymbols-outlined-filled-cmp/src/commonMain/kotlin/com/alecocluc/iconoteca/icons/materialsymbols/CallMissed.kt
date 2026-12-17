package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CallMissed: ImageVector
    get() {
        if (_CallMissed != null) {
            return _CallMissed!!
        }
        _CallMissed = ImageVector.Builder(
            name = "CallMissed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(485f, 694f)
                lineTo(180f, 389f)
                lineTo(180f, 601f)
                lineTo(120f, 601f)
                lineTo(120f, 283f)
                lineTo(431f, 283f)
                lineTo(431f, 343f)
                lineTo(219f, 343f)
                lineTo(485f, 609f)
                lineTo(799f, 295f)
                lineTo(841f, 338f)
                lineTo(485f, 694f)
                close()
            }
        }.build()
        return _CallMissed!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed: ImageVector? = null
