package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PillOff: ImageVector
    get() {
        if (_PillOff != null) {
            return _PillOff!!
        }
        _PillOff = ImageVector.Builder(
            name = "PillOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(679f, 599f)
                lineTo(361f, 281f)
                lineTo(456f, 186f)
                quadTo(488f, 154f, 529f, 137f)
                quadTo(570f, 120f, 615f, 120f)
                quadTo(709f, 120f, 774.5f, 185.5f)
                quadTo(840f, 251f, 840f, 345f)
                quadTo(840f, 390f, 823f, 431f)
                quadTo(806f, 472f, 774f, 504f)
                lineTo(679f, 599f)
                close()
                moveTo(813f, 903f)
                lineTo(594f, 684f)
                lineTo(504f, 774f)
                quadTo(472f, 806f, 431f, 823f)
                quadTo(390f, 840f, 345f, 840f)
                quadTo(251f, 840f, 185.5f, 774.5f)
                quadTo(120f, 709f, 120f, 615f)
                quadTo(120f, 570f, 137f, 529f)
                quadTo(154f, 488f, 186f, 456f)
                lineTo(276f, 366f)
                lineTo(64f, 154f)
                lineTo(107f, 111f)
                lineTo(856f, 861f)
                lineTo(813f, 903f)
                close()
            }
        }.build()
        return _PillOff!!
    }

@Suppress("ObjectPropertyName")
private var _PillOff: ImageVector? = null
