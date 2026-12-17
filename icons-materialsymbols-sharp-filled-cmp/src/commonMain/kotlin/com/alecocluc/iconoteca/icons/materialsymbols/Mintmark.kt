package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Mintmark: ImageVector
    get() {
        if (_Mintmark != null) {
            return _Mintmark!!
        }
        _Mintmark = ImageVector.Builder(
            name = "Mintmark",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(532f, 840f)
                lineTo(532f, 780f)
                lineTo(738f, 780f)
                lineTo(532f, 574f)
                lineTo(532f, 491f)
                lineTo(779f, 738f)
                lineTo(779f, 532f)
                lineTo(840f, 532f)
                lineTo(840f, 840f)
                lineTo(532f, 840f)
                close()
                moveTo(249f, 676f)
                lineTo(249f, 634f)
                lineTo(122f, 634f)
                lineTo(122f, 574f)
                lineTo(370f, 574f)
                lineTo(370f, 428f)
                lineTo(122f, 428f)
                lineTo(122f, 162f)
                lineTo(249f, 162f)
                lineTo(249f, 120f)
                lineTo(309f, 120f)
                lineTo(309f, 162f)
                lineTo(431f, 162f)
                lineTo(431f, 222f)
                lineTo(182f, 222f)
                lineTo(182f, 368f)
                lineTo(431f, 368f)
                lineTo(431f, 634f)
                lineTo(309f, 634f)
                lineTo(309f, 676f)
                lineTo(249f, 676f)
                close()
            }
        }.build()
        return _Mintmark!!
    }

@Suppress("ObjectPropertyName")
private var _Mintmark: ImageVector? = null
