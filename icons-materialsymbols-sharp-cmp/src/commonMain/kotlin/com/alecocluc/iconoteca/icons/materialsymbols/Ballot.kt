package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Ballot: ImageVector
    get() {
        if (_Ballot != null) {
            return _Ballot!!
        }
        _Ballot = ImageVector.Builder(
            name = "Ballot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453f, 395f)
                lineTo(681f, 395f)
                lineTo(681f, 335f)
                lineTo(453f, 335f)
                lineTo(453f, 395f)
                close()
                moveTo(453f, 625f)
                lineTo(681f, 625f)
                lineTo(681f, 565f)
                lineTo(453f, 565f)
                lineTo(453f, 625f)
                close()
                moveTo(296f, 417f)
                lineTo(400f, 417f)
                lineTo(400f, 313f)
                lineTo(296f, 313f)
                lineTo(296f, 417f)
                close()
                moveTo(296f, 647f)
                lineTo(400f, 647f)
                lineTo(400f, 543f)
                lineTo(296f, 543f)
                lineTo(296f, 647f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Ballot!!
    }

@Suppress("ObjectPropertyName")
private var _Ballot: ImageVector? = null
