package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Tune: ImageVector
    get() {
        if (_Tune != null) {
            return _Tune!!
        }
        _Tune = ImageVector.Builder(
            name = "Tune",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(427f, 840f)
                lineTo(427f, 615f)
                lineTo(487f, 615f)
                lineTo(487f, 698f)
                lineTo(840f, 698f)
                lineTo(840f, 758f)
                lineTo(487f, 758f)
                lineTo(487f, 840f)
                lineTo(427f, 840f)
                close()
                moveTo(120f, 758f)
                lineTo(120f, 698f)
                lineTo(367f, 698f)
                lineTo(367f, 758f)
                lineTo(120f, 758f)
                close()
                moveTo(307f, 592f)
                lineTo(307f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(307f, 450f)
                lineTo(307f, 366f)
                lineTo(367f, 366f)
                lineTo(367f, 592f)
                lineTo(307f, 592f)
                close()
                moveTo(427f, 510f)
                lineTo(427f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(427f, 510f)
                close()
                moveTo(593f, 345f)
                lineTo(593f, 120f)
                lineTo(653f, 120f)
                lineTo(653f, 202f)
                lineTo(840f, 202f)
                lineTo(840f, 262f)
                lineTo(653f, 262f)
                lineTo(653f, 345f)
                lineTo(593f, 345f)
                close()
                moveTo(120f, 262f)
                lineTo(120f, 202f)
                lineTo(533f, 202f)
                lineTo(533f, 262f)
                lineTo(120f, 262f)
                close()
            }
        }.build()
        return _Tune!!
    }

@Suppress("ObjectPropertyName")
private var _Tune: ImageVector? = null
