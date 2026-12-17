package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Inventory: ImageVector
    get() {
        if (_Inventory != null) {
            return _Inventory!!
        }
        _Inventory = ImageVector.Builder(
            name = "Inventory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(620f, 801f)
                lineTo(460f, 641f)
                lineTo(503f, 598f)
                lineTo(620f, 715f)
                lineTo(859f, 476f)
                lineTo(902f, 519f)
                lineTo(620f, 801f)
                close()
                moveTo(840f, 387f)
                lineTo(780f, 387f)
                lineTo(780f, 180f)
                lineTo(720f, 180f)
                lineTo(720f, 270f)
                lineTo(240f, 270f)
                lineTo(240f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(431f, 780f)
                lineTo(431f, 840f)
                lineTo(180f, 840f)
                quadTo(154f, 840f, 137f, 823f)
                quadTo(120f, 806f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 154f, 137f, 137f)
                quadTo(154f, 120f, 180f, 120f)
                lineTo(382f, 120f)
                quadTo(389f, 85f, 416.5f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543.5f, 62.5f)
                quadTo(571f, 85f, 578f, 120f)
                lineTo(780f, 120f)
                quadTo(806f, 120f, 823f, 137f)
                quadTo(840f, 154f, 840f, 180f)
                lineTo(840f, 387f)
                close()
                moveTo(508.5f, 168.5f)
                quadTo(520f, 157f, 520f, 140f)
                quadTo(520f, 123f, 508.5f, 111.5f)
                quadTo(497f, 100f, 480f, 100f)
                quadTo(463f, 100f, 451.5f, 111.5f)
                quadTo(440f, 123f, 440f, 140f)
                quadTo(440f, 157f, 451.5f, 168.5f)
                quadTo(463f, 180f, 480f, 180f)
                quadTo(497f, 180f, 508.5f, 168.5f)
                close()
            }
        }.build()
        return _Inventory!!
    }

@Suppress("ObjectPropertyName")
private var _Inventory: ImageVector? = null
