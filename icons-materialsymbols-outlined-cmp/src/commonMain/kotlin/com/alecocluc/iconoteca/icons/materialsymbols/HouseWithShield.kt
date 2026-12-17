package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HouseWithShield: ImageVector
    get() {
        if (_HouseWithShield != null) {
            return _HouseWithShield!!
        }
        _HouseWithShield = ImageVector.Builder(
            name = "HouseWithShield",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 705f)
                quadTo(541f, 690f, 580.5f, 635f)
                quadTo(620f, 580f, 620f, 513.72f)
                lineTo(620f, 424.77f)
                lineTo(480f, 355f)
                lineTo(340f, 424.77f)
                lineTo(340f, 513.72f)
                quadTo(340f, 580f, 379.81f, 635.02f)
                quadTo(419.63f, 690.04f, 480f, 705f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _HouseWithShield!!
    }

@Suppress("ObjectPropertyName")
private var _HouseWithShield: ImageVector? = null
