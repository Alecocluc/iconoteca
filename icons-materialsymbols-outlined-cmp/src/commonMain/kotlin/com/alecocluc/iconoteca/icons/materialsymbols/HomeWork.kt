package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HomeWork: ImageVector
    get() {
        if (_HomeWork != null) {
            return _HomeWork!!
        }
        _HomeWork = ImageVector.Builder(
            name = "HomeWork",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(697f, 337f)
                lineTo(757f, 337f)
                lineTo(757f, 277f)
                lineTo(697f, 277f)
                lineTo(697f, 337f)
                close()
                moveTo(697f, 508f)
                lineTo(757f, 508f)
                lineTo(757f, 448f)
                lineTo(697f, 448f)
                lineTo(697f, 508f)
                close()
                moveTo(697f, 678f)
                lineTo(757f, 678f)
                lineTo(757f, 618f)
                lineTo(697f, 618f)
                lineTo(697f, 678f)
                close()
                moveTo(641f, 840f)
                lineTo(641f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 180f)
                lineTo(465f, 180f)
                lineTo(465f, 292f)
                lineTo(405f, 250f)
                lineTo(405f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 840f)
                lineTo(641f, 840f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 450f)
                lineTo(311f, 256f)
                lineTo(581f, 450f)
                lineTo(581f, 840f)
                lineTo(364f, 840f)
                lineTo(364f, 639f)
                lineTo(258f, 639f)
                lineTo(258f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(100f, 780f)
                lineTo(198f, 780f)
                lineTo(198f, 579f)
                lineTo(424f, 579f)
                lineTo(424f, 780f)
                lineTo(521f, 780f)
                lineTo(521f, 481f)
                lineTo(311f, 330f)
                lineTo(100f, 481.42f)
                lineTo(100f, 780f)
                close()
                moveTo(641f, 415f)
                close()
                moveTo(424f, 780f)
                lineTo(424f, 579f)
                lineTo(198f, 579f)
                lineTo(198f, 780f)
                lineTo(198f, 579f)
                lineTo(424f, 579f)
                lineTo(424f, 780f)
                close()
            }
        }.build()
        return _HomeWork!!
    }

@Suppress("ObjectPropertyName")
private var _HomeWork: ImageVector? = null
