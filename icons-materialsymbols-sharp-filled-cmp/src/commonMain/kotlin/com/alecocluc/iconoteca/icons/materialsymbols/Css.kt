package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Css: ImageVector
    get() {
        if (_Css != null) {
            return _Css!!
        }
        _Css = ImageVector.Builder(
            name = "Css",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 600f)
                lineTo(380f, 520f)
                lineTo(428f, 520f)
                lineTo(428f, 552f)
                lineTo(532f, 552f)
                lineTo(532f, 499f)
                lineTo(380f, 499f)
                lineTo(380f, 360f)
                lineTo(580f, 360f)
                lineTo(580f, 440f)
                lineTo(532f, 440f)
                lineTo(532f, 408f)
                lineTo(428f, 408f)
                lineTo(428f, 461f)
                lineTo(580f, 461f)
                lineTo(580f, 600f)
                lineTo(380f, 600f)
                close()
                moveTo(640f, 600f)
                lineTo(640f, 520f)
                lineTo(688f, 520f)
                lineTo(688f, 552f)
                lineTo(792f, 552f)
                lineTo(792f, 499f)
                lineTo(640f, 499f)
                lineTo(640f, 360f)
                lineTo(840f, 360f)
                lineTo(840f, 440f)
                lineTo(792f, 440f)
                lineTo(792f, 408f)
                lineTo(688f, 408f)
                lineTo(688f, 461f)
                lineTo(840f, 461f)
                lineTo(840f, 600f)
                lineTo(640f, 600f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(320f, 360f)
                lineTo(320f, 440f)
                lineTo(272f, 440f)
                lineTo(272f, 408f)
                lineTo(168f, 408f)
                lineTo(168f, 552f)
                lineTo(272f, 552f)
                lineTo(272f, 520f)
                lineTo(320f, 520f)
                lineTo(320f, 600f)
                lineTo(120f, 600f)
                close()
            }
        }.build()
        return _Css!!
    }

@Suppress("ObjectPropertyName")
private var _Css: ImageVector? = null
