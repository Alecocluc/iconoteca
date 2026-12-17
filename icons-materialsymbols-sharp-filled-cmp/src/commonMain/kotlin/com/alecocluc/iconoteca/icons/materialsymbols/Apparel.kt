package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Apparel: ImageVector
    get() {
        if (_Apparel != null) {
            return _Apparel!!
        }
        _Apparel = ImageVector.Builder(
            name = "Apparel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 391f)
                lineTo(154f, 445f)
                lineTo(52f, 269f)
                lineTo(307f, 120f)
                lineTo(395f, 120f)
                lineTo(395f, 159f)
                quadTo(395f, 197f, 419f, 221f)
                quadTo(443f, 245f, 481f, 245f)
                quadTo(519f, 245f, 542.5f, 221f)
                quadTo(566f, 197f, 566f, 159f)
                lineTo(566f, 120f)
                lineTo(654f, 120f)
                lineTo(909f, 269f)
                lineTo(803f, 449f)
                lineTo(707f, 389f)
                lineTo(707f, 840f)
                lineTo(250f, 840f)
                lineTo(250f, 391f)
                close()
            }
        }.build()
        return _Apparel!!
    }

@Suppress("ObjectPropertyName")
private var _Apparel: ImageVector? = null
