package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Merge: ImageVector
    get() {
        if (_Merge != null) {
            return _Merge!!
        }
        _Merge = ImageVector.Builder(
            name = "Merge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 840f)
                lineTo(214f, 798f)
                lineTo(450f, 562f)
                lineTo(450f, 234f)
                lineTo(360f, 324f)
                lineTo(318f, 282f)
                lineTo(480f, 120f)
                lineTo(642f, 282f)
                lineTo(600f, 324f)
                lineTo(510f, 234f)
                lineTo(510f, 562f)
                lineTo(746f, 798f)
                lineTo(704f, 840f)
                lineTo(480f, 616f)
                lineTo(256f, 840f)
                close()
            }
        }.build()
        return _Merge!!
    }

@Suppress("ObjectPropertyName")
private var _Merge: ImageVector? = null
