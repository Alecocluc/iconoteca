package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Unarchive: ImageVector
    get() {
        if (_Unarchive != null) {
            return _Unarchive!!
        }
        _Unarchive = ImageVector.Builder(
            name = "Unarchive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 379f)
                lineTo(324f, 535f)
                lineTo(364f, 575f)
                lineTo(450f, 489f)
                lineTo(450f, 690f)
                lineTo(510f, 690f)
                lineTo(510f, 489f)
                lineTo(596f, 575f)
                lineTo(636f, 535f)
                lineTo(480f, 379f)
                close()
                moveTo(180f, 286f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 286f)
                lineTo(180f, 286f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 231f)
                lineTo(202f, 120f)
                lineTo(757f, 120f)
                lineTo(840f, 231f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(197f, 226f)
                lineTo(762f, 226f)
                lineTo(726f, 180f)
                lineTo(233f, 180f)
                lineTo(197f, 226f)
                close()
                moveTo(480f, 533f)
                close()
            }
        }.build()
        return _Unarchive!!
    }

@Suppress("ObjectPropertyName")
private var _Unarchive: ImageVector? = null
