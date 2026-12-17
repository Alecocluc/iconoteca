package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Mintmark: ImageVector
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
                lineTo(182f, 428f)
                quadTo(156f, 428f, 139f, 411f)
                quadTo(122f, 394f, 122f, 368f)
                lineTo(122f, 222f)
                quadTo(122f, 196f, 139f, 179f)
                quadTo(156f, 162f, 182f, 162f)
                lineTo(249f, 162f)
                lineTo(249f, 120f)
                lineTo(309f, 120f)
                lineTo(309f, 162f)
                lineTo(431f, 162f)
                lineTo(431f, 222f)
                lineTo(182f, 222f)
                lineTo(182f, 368f)
                lineTo(370f, 368f)
                quadTo(396f, 368f, 413.5f, 385f)
                quadTo(431f, 402f, 431f, 428f)
                lineTo(431f, 574f)
                quadTo(431f, 600f, 413.5f, 617f)
                quadTo(396f, 634f, 370f, 634f)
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
