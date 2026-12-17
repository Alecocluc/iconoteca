package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TabletAndroid: ImageVector
    get() {
        if (_TabletAndroid != null) {
            return _TabletAndroid!!
        }
        _TabletAndroid = ImageVector.Builder(
            name = "TabletAndroid",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 920f)
                lineTo(120f, 40f)
                lineTo(840f, 40f)
                lineTo(840f, 920f)
                lineTo(120f, 920f)
                close()
                moveTo(180f, 770f)
                lineTo(180f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 770f)
                lineTo(180f, 770f)
                close()
                moveTo(398f, 835f)
                lineTo(562f, 835f)
                lineTo(562f, 795f)
                lineTo(398f, 795f)
                lineTo(398f, 835f)
                close()
                moveTo(180f, 710f)
                lineTo(780f, 710f)
                lineTo(780f, 190f)
                lineTo(180f, 190f)
                lineTo(180f, 710f)
                close()
                moveTo(180f, 130f)
                lineTo(780f, 130f)
                lineTo(780f, 100f)
                lineTo(180f, 100f)
                lineTo(180f, 130f)
                close()
                moveTo(180f, 130f)
                lineTo(180f, 100f)
                lineTo(180f, 130f)
                close()
                moveTo(180f, 770f)
                lineTo(180f, 860f)
                lineTo(180f, 770f)
                close()
            }
        }.build()
        return _TabletAndroid!!
    }

@Suppress("ObjectPropertyName")
private var _TabletAndroid: ImageVector? = null
