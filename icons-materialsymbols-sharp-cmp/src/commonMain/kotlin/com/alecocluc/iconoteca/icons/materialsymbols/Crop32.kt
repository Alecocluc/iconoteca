package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Crop32: ImageVector
    get() {
        if (_Crop32 != null) {
            return _Crop32!!
        }
        _Crop32 = ImageVector.Builder(
            name = "Crop32",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 720f)
                lineTo(120f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 720f)
                lineTo(120f, 720f)
                close()
                moveTo(180f, 660f)
                lineTo(780f, 660f)
                lineTo(780f, 300f)
                lineTo(180f, 300f)
                lineTo(180f, 660f)
                close()
                moveTo(180f, 660f)
                lineTo(180f, 300f)
                lineTo(180f, 660f)
                close()
            }
        }.build()
        return _Crop32!!
    }

@Suppress("ObjectPropertyName")
private var _Crop32: ImageVector? = null
