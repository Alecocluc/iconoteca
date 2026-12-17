package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignVerticalTop: ImageVector
    get() {
        if (_AlignVerticalTop != null) {
            return _AlignVerticalTop!!
        }
        _AlignVerticalTop = ImageVector.Builder(
            name = "AlignVerticalTop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 880f)
                lineTo(290f, 240f)
                lineTo(390f, 240f)
                lineTo(390f, 880f)
                lineTo(290f, 880f)
                close()
                moveTo(570f, 640f)
                lineTo(570f, 240f)
                lineTo(670f, 240f)
                lineTo(670f, 640f)
                lineTo(570f, 640f)
                close()
                moveTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(80f, 140f)
                close()
            }
        }.build()
        return _AlignVerticalTop!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalTop: ImageVector? = null
