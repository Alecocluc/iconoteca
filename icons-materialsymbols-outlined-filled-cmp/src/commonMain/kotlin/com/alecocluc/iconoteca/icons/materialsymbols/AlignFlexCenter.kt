package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignFlexCenter: ImageVector
    get() {
        if (_AlignFlexCenter != null) {
            return _AlignFlexCenter!!
        }
        _AlignFlexCenter = ImageVector.Builder(
            name = "AlignFlexCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(460f, 880f)
                lineTo(460f, 530f)
                lineTo(110f, 530f)
                lineTo(110f, 430f)
                lineTo(460f, 430f)
                lineTo(460f, 80f)
                lineTo(520f, 80f)
                lineTo(520f, 430f)
                lineTo(850f, 430f)
                lineTo(850f, 530f)
                lineTo(520f, 530f)
                lineTo(520f, 880f)
                lineTo(460f, 880f)
                close()
            }
        }.build()
        return _AlignFlexCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignFlexCenter: ImageVector? = null
