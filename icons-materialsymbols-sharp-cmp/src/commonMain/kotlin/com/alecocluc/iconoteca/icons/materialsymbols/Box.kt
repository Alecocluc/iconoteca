package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Box: ImageVector
    get() {
        if (_Box != null) {
            return _Box!!
        }
        _Box = ImageVector.Builder(
            name = "Box",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 286f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 286f)
                lineTo(640f, 286f)
                lineTo(640f, 628f)
                lineTo(480f, 548f)
                lineTo(320f, 628f)
                lineTo(320f, 286f)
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
                moveTo(380f, 286f)
                lineTo(380f, 531f)
                lineTo(480f, 481f)
                lineTo(580f, 531f)
                lineTo(580f, 286f)
                lineTo(380f, 286f)
                close()
                moveTo(180f, 286f)
                lineTo(780f, 286f)
                lineTo(180f, 286f)
                close()
            }
        }.build()
        return _Box!!
    }

@Suppress("ObjectPropertyName")
private var _Box: ImageVector? = null
