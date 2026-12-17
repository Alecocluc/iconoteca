package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SignalCellularNull: ImageVector
    get() {
        if (_SignalCellularNull != null) {
            return _SignalCellularNull!!
        }
        _SignalCellularNull = ImageVector.Builder(
            name = "SignalCellularNull",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 880f)
                quadTo(132f, 880f, 124.5f, 861.5f)
                quadTo(117f, 843f, 131f, 829f)
                lineTo(829f, 131f)
                quadTo(843f, 117f, 861.5f, 124.5f)
                quadTo(880f, 132f, 880f, 152f)
                lineTo(880f, 835f)
                quadTo(880f, 854f, 867f, 867f)
                quadTo(854f, 880f, 835f, 880f)
                lineTo(152f, 880f)
                close()
                moveTo(224f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 224f)
                lineTo(224f, 820f)
                close()
            }
        }.build()
        return _SignalCellularNull!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularNull: ImageVector? = null
