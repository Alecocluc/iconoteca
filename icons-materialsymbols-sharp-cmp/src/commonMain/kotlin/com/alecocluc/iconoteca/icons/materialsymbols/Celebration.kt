package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Celebration: ImageVector
    get() {
        if (_Celebration != null) {
            return _Celebration!!
        }
        _Celebration = ImageVector.Builder(
            name = "Celebration",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(266f, 360f)
                lineTo(603f, 693f)
                lineTo(80f, 880f)
                close()
                moveTo(181f, 779f)
                lineTo(495f, 667f)
                lineTo(292f, 463f)
                lineTo(181f, 779f)
                close()
                moveTo(557f, 515f)
                lineTo(523f, 481f)
                lineTo(845f, 159f)
                lineTo(942f, 257f)
                lineTo(908f, 291f)
                lineTo(845f, 227f)
                lineTo(557f, 515f)
                close()
                moveTo(398f, 360f)
                lineTo(364f, 326f)
                lineTo(445f, 245f)
                lineTo(366f, 166f)
                lineTo(400f, 132f)
                lineTo(513f, 245f)
                lineTo(398f, 360f)
                close()
                moveTo(479f, 437f)
                lineTo(445f, 403f)
                lineTo(645f, 203f)
                lineTo(535f, 93f)
                lineTo(569f, 59f)
                lineTo(713f, 203f)
                lineTo(479f, 437f)
                close()
                moveTo(637f, 596f)
                lineTo(603f, 562f)
                lineTo(735f, 430f)
                lineTo(869f, 564f)
                lineTo(835f, 598f)
                lineTo(735f, 498f)
                lineTo(637f, 596f)
                close()
                moveTo(181f, 779f)
                close()
            }
        }.build()
        return _Celebration!!
    }

@Suppress("ObjectPropertyName")
private var _Celebration: ImageVector? = null
