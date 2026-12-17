package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Abc: ImageVector
    get() {
        if (_Abc != null) {
            return _Abc!!
        }
        _Abc = ImageVector.Builder(
            name = "Abc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(633f, 600f)
                lineTo(633f, 360f)
                lineTo(840f, 360f)
                lineTo(840f, 440f)
                lineTo(792f, 440f)
                lineTo(792f, 408f)
                lineTo(681f, 408f)
                lineTo(681f, 552f)
                lineTo(792f, 552f)
                lineTo(792f, 520f)
                lineTo(840f, 520f)
                lineTo(840f, 600f)
                lineTo(633f, 600f)
                close()
                moveTo(380f, 600f)
                lineTo(380f, 360f)
                lineTo(563f, 360f)
                lineTo(587f, 384f)
                lineTo(587f, 456f)
                lineTo(563f, 480f)
                lineTo(587f, 504f)
                lineTo(587f, 576f)
                lineTo(563f, 600f)
                lineTo(380f, 600f)
                close()
                moveTo(428f, 456f)
                lineTo(539f, 456f)
                lineTo(539f, 408f)
                lineTo(428f, 408f)
                lineTo(428f, 456f)
                close()
                moveTo(428f, 552f)
                lineTo(539f, 552f)
                lineTo(539f, 504f)
                lineTo(428f, 504f)
                lineTo(428f, 552f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(327f, 360f)
                lineTo(327f, 600f)
                lineTo(279f, 600f)
                lineTo(279f, 523f)
                lineTo(168f, 523f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(168f, 475f)
                lineTo(279f, 475f)
                lineTo(279f, 408f)
                lineTo(168f, 408f)
                lineTo(168f, 475f)
                close()
            }
        }.build()
        return _Abc!!
    }

@Suppress("ObjectPropertyName")
private var _Abc: ImageVector? = null
