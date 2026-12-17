package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileText2: ImageVector
    get() {
        if (_MobileText2 != null) {
            return _MobileText2!!
        }
        _MobileText2 = ImageVector.Builder(
            name = "MobileText2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 461f)
                lineTo(638f, 461f)
                lineTo(638f, 401f)
                lineTo(320f, 401f)
                lineTo(320f, 461f)
                close()
                moveTo(360f, 571f)
                lineTo(598f, 571f)
                lineTo(598f, 511f)
                lineTo(360f, 511f)
                lineTo(360f, 571f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileText2!!
    }

@Suppress("ObjectPropertyName")
private var _MobileText2: ImageVector? = null
