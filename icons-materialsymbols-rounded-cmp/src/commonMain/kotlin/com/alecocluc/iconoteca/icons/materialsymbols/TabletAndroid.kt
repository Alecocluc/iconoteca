package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TabletAndroid: ImageVector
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
                moveTo(180f, 920f)
                quadTo(155.25f, 920f, 137.63f, 902.37f)
                quadTo(120f, 884.75f, 120f, 860f)
                lineTo(120f, 100f)
                quadTo(120f, 75.25f, 137.63f, 57.62f)
                quadTo(155.25f, 40f, 180f, 40f)
                lineTo(780f, 40f)
                quadTo(804.75f, 40f, 822.38f, 57.62f)
                quadTo(840f, 75.25f, 840f, 100f)
                lineTo(840f, 860f)
                quadTo(840f, 884.75f, 822.38f, 902.37f)
                quadTo(804.75f, 920f, 780f, 920f)
                lineTo(180f, 920f)
                close()
                moveTo(180f, 770f)
                lineTo(180f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 770f)
                lineTo(180f, 770f)
                close()
                moveTo(418f, 835f)
                lineTo(542f, 835f)
                quadTo(550f, 835f, 556f, 829f)
                quadTo(562f, 823f, 562f, 815f)
                quadTo(562f, 807f, 556f, 801f)
                quadTo(550f, 795f, 542f, 795f)
                lineTo(418f, 795f)
                quadTo(410f, 795f, 404f, 801f)
                quadTo(398f, 807f, 398f, 815f)
                quadTo(398f, 823f, 404f, 829f)
                quadTo(410f, 835f, 418f, 835f)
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
