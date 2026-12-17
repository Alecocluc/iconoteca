package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Warehouse: ImageVector
    get() {
        if (_Warehouse != null) {
            return _Warehouse!!
        }
        _Warehouse = ImageVector.Builder(
            name = "Warehouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 780f)
                lineTo(80f, 321f)
                quadTo(80f, 302f, 90.5f, 287f)
                quadTo(101f, 272f, 118f, 265f)
                lineTo(458f, 129f)
                quadTo(469f, 124f, 480f, 124f)
                quadTo(491f, 124f, 502f, 129f)
                lineTo(842f, 265f)
                quadTo(859f, 272f, 869.5f, 287f)
                quadTo(880f, 302f, 880f, 321f)
                lineTo(880f, 780f)
                quadTo(880f, 805f, 862.5f, 822.5f)
                quadTo(845f, 840f, 820f, 840f)
                lineTo(640f, 840f)
                lineTo(640f, 520f)
                lineTo(320f, 520f)
                lineTo(320f, 840f)
                lineTo(140f, 840f)
                quadTo(115f, 840f, 97.5f, 822.5f)
                quadTo(80f, 805f, 80f, 780f)
                close()
                moveTo(370f, 840f)
                lineTo(370f, 780f)
                lineTo(430f, 780f)
                lineTo(430f, 840f)
                lineTo(370f, 840f)
                close()
                moveTo(450f, 720f)
                lineTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 720f)
                lineTo(450f, 720f)
                close()
                moveTo(530f, 840f)
                lineTo(530f, 780f)
                lineTo(590f, 780f)
                lineTo(590f, 840f)
                lineTo(530f, 840f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
