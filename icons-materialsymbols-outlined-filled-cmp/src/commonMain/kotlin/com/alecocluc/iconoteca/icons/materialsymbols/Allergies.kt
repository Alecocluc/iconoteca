package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Allergies: ImageVector
    get() {
        if (_Allergies != null) {
            return _Allergies!!
        }
        _Allergies = ImageVector.Builder(
            name = "Allergies",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(284f, 538f)
                lineTo(356f, 502f)
                lineTo(276f, 342f)
                lineTo(204f, 378f)
                lineTo(284f, 538f)
                close()
                moveTo(380f, 720f)
                lineTo(460f, 720f)
                lineTo(460f, 430f)
                lineTo(376f, 262f)
                lineTo(304f, 298f)
                lineTo(380f, 450f)
                lineTo(380f, 720f)
                close()
                moveTo(500f, 720f)
                lineTo(580f, 720f)
                lineTo(580f, 450f)
                lineTo(656f, 298f)
                lineTo(584f, 262f)
                lineTo(500f, 430f)
                lineTo(500f, 720f)
                close()
                moveTo(676f, 538f)
                lineTo(756f, 378f)
                lineTo(684f, 342f)
                lineTo(604f, 502f)
                lineTo(676f, 538f)
                close()
            }
        }.build()
        return _Allergies!!
    }

@Suppress("ObjectPropertyName")
private var _Allergies: ImageVector? = null
