package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SyncAlt: ImageVector
    get() {
        if (_SyncAlt != null) {
            return _SyncAlt!!
        }
        _SyncAlt = ImageVector.Builder(
            name = "SyncAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(271f, 840f)
                lineTo(80f, 649f)
                lineTo(272f, 457f)
                lineTo(314f, 499f)
                lineTo(194f, 619f)
                lineTo(840f, 619f)
                lineTo(840f, 679f)
                lineTo(194f, 679f)
                lineTo(313f, 798f)
                lineTo(271f, 840f)
                close()
                moveTo(689f, 503f)
                lineTo(647f, 461f)
                lineTo(766f, 342f)
                lineTo(120f, 342f)
                lineTo(120f, 282f)
                lineTo(766f, 282f)
                lineTo(646f, 162f)
                lineTo(688f, 120f)
                lineTo(880f, 312f)
                lineTo(689f, 503f)
                close()
            }
        }.build()
        return _SyncAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SyncAlt: ImageVector? = null
