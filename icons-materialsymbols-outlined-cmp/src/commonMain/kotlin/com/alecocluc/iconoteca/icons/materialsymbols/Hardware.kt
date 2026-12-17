package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Hardware: ImageVector
    get() {
        if (_Hardware != null) {
            return _Hardware!!
        }
        _Hardware = ImageVector.Builder(
            name = "Hardware",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(394f, 840f)
                quadTo(378f, 840f, 369f, 826.5f)
                quadTo(360f, 813f, 360f, 796f)
                lineTo(360f, 320f)
                lineTo(160f, 320f)
                quadTo(160f, 237f, 218.5f, 178.5f)
                quadTo(277f, 120f, 360f, 120f)
                lineTo(600f, 120f)
                lineTo(600f, 262f)
                lineTo(740f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 464f)
                lineTo(740f, 464f)
                lineTo(600f, 322f)
                lineTo(600f, 796f)
                quadTo(600f, 814f, 587f, 827f)
                quadTo(574f, 840f, 556f, 840f)
                lineTo(394f, 840f)
                close()
                moveTo(420f, 780f)
                lineTo(540f, 780f)
                lineTo(540f, 543f)
                lineTo(420f, 543f)
                lineTo(420f, 780f)
                close()
                moveTo(420f, 483f)
                lineTo(540f, 483f)
                lineTo(540f, 180f)
                lineTo(360f, 180f)
                quadTo(321f, 180f, 285f, 202f)
                quadTo(249f, 224f, 234f, 260f)
                lineTo(420f, 260f)
                lineTo(420f, 483f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Hardware!!
    }

@Suppress("ObjectPropertyName")
private var _Hardware: ImageVector? = null
