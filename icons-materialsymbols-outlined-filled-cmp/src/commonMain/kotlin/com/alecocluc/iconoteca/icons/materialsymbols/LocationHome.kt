package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationHome: ImageVector
    get() {
        if (_LocationHome != null) {
            return _LocationHome!!
        }
        _LocationHome = ImageVector.Builder(
            name = "LocationHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(558f, 558f)
                quadTo(590f, 526f, 590f, 480f)
                quadTo(590f, 434f, 558f, 402f)
                quadTo(526f, 370f, 480f, 370f)
                quadTo(434f, 370f, 402f, 402f)
                quadTo(370f, 434f, 370f, 480f)
                quadTo(370f, 526f, 402f, 558f)
                quadTo(434f, 590f, 480f, 590f)
                quadTo(526f, 590f, 558f, 558f)
                close()
                moveTo(220f, 780f)
                lineTo(732f, 780f)
                quadTo(732f, 766f, 730f, 753f)
                quadTo(728f, 740f, 718f, 732f)
                quadTo(666f, 692f, 605.5f, 671f)
                quadTo(545f, 650f, 479f, 650f)
                quadTo(414f, 650f, 353.5f, 671f)
                quadTo(293f, 692f, 242f, 732f)
                quadTo(231f, 740f, 225.5f, 753f)
                quadTo(220f, 766f, 220f, 780f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _LocationHome!!
    }

@Suppress("ObjectPropertyName")
private var _LocationHome: ImageVector? = null
