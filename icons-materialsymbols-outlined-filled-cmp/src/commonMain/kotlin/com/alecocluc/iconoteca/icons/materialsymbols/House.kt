package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.House: ImageVector
    get() {
        if (_House != null) {
            return _House!!
        }
        _House = ImageVector.Builder(
            name = "House",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 800f)
                lineTo(201f, 408f)
                lineTo(76f, 503f)
                lineTo(40f, 456f)
                lineTo(480f, 120f)
                lineTo(658f, 256f)
                lineTo(658f, 160f)
                lineTo(758f, 160f)
                lineTo(758f, 332f)
                lineTo(920f, 456f)
                lineTo(883f, 503f)
                lineTo(758f, 407f)
                lineTo(758f, 800f)
                lineTo(570f, 800f)
                lineTo(570f, 560f)
                lineTo(390f, 560f)
                lineTo(390f, 800f)
                lineTo(201f, 800f)
                close()
                moveTo(395f, 390f)
                lineTo(565f, 390f)
                quadTo(565f, 357f, 539.5f, 335.5f)
                quadTo(514f, 314f, 480f, 314f)
                quadTo(446f, 314f, 420.5f, 335.5f)
                quadTo(395f, 357f, 395f, 390f)
                close()
            }
        }.build()
        return _House!!
    }

@Suppress("ObjectPropertyName")
private var _House: ImageVector? = null
