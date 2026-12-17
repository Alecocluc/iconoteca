package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NestMultiRoom: ImageVector
    get() {
        if (_NestMultiRoom != null) {
            return _NestMultiRoom!!
        }
        _NestMultiRoom = ImageVector.Builder(
            name = "NestMultiRoom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 780f)
                lineTo(530f, 780f)
                lineTo(530f, 635f)
                lineTo(220f, 635f)
                lineTo(220f, 780f)
                close()
                moveTo(590f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 635f)
                lineTo(590f, 635f)
                lineTo(590f, 780f)
                close()
                moveTo(220f, 575f)
                lineTo(370f, 575f)
                lineTo(370f, 430f)
                lineTo(220f, 430f)
                lineTo(220f, 575f)
                close()
                moveTo(430f, 575f)
                lineTo(740f, 575f)
                lineTo(740f, 430f)
                lineTo(430f, 430f)
                lineTo(430f, 575f)
                close()
                moveTo(247f, 370f)
                lineTo(713f, 370f)
                lineTo(480f, 197f)
                lineTo(247f, 370f)
                close()
                moveTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(452.3f, 141f, 461.34f, 138f)
                quadTo(470.39f, 135f, 480.2f, 135f)
                quadTo(490f, 135f, 498.91f, 138f)
                quadTo(507.83f, 141f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
            }
        }.build()
        return _NestMultiRoom!!
    }

@Suppress("ObjectPropertyName")
private var _NestMultiRoom: ImageVector? = null
