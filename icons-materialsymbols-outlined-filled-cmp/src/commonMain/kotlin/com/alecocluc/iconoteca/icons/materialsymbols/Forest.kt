package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Forest: ImageVector
    get() {
        if (_Forest != null) {
            return _Forest!!
        }
        _Forest = ImageVector.Builder(
            name = "Forest",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(543f, 880f)
                lineTo(543f, 761f)
                lineTo(658f, 761f)
                lineTo(658f, 880f)
                lineTo(543f, 880f)
                close()
                moveTo(303f, 880f)
                lineTo(303f, 731f)
                lineTo(0f, 731f)
                lineTo(189f, 457f)
                lineTo(94f, 457f)
                lineTo(360f, 80f)
                lineTo(626f, 457f)
                lineTo(532f, 457f)
                lineTo(721f, 731f)
                lineTo(418f, 731f)
                lineTo(418f, 880f)
                lineTo(303f, 880f)
                close()
                moveTo(758f, 731f)
                lineTo(590f, 487f)
                lineTo(683f, 487f)
                lineTo(499f, 223f)
                lineTo(600f, 80f)
                lineTo(866f, 457f)
                lineTo(772f, 457f)
                lineTo(960f, 731f)
                lineTo(758f, 731f)
                close()
            }
        }.build()
        return _Forest!!
    }

@Suppress("ObjectPropertyName")
private var _Forest: ImageVector? = null
