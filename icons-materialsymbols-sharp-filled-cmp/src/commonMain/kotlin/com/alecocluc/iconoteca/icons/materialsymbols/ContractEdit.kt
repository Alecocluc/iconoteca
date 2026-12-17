package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ContractEdit: ImageVector
    get() {
        if (_ContractEdit != null) {
            return _ContractEdit!!
        }
        _ContractEdit = ImageVector.Builder(
            name = "ContractEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 880f)
                lineTo(225f, 880f)
                quadTo(181f, 880f, 150.5f, 849.5f)
                quadTo(120f, 819f, 120f, 775f)
                lineTo(120f, 640f)
                lineTo(240f, 640f)
                lineTo(240f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 392f)
                lineTo(780f, 452f)
                lineTo(780f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 640f)
                lineTo(592f, 640f)
                lineTo(500f, 732f)
                lineTo(500f, 880f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(823f, 495f)
                lineTo(945f, 617f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(360f, 440f)
                lineTo(360f, 380f)
                lineTo(720f, 380f)
                lineTo(720f, 440f)
                lineTo(360f, 440f)
                close()
                moveTo(360f, 320f)
                lineTo(360f, 260f)
                lineTo(720f, 260f)
                lineTo(720f, 320f)
                lineTo(360f, 320f)
                close()
                moveTo(823f, 656f)
                lineTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(785f, 618f)
                lineTo(823f, 656f)
                close()
            }
        }.build()
        return _ContractEdit!!
    }

@Suppress("ObjectPropertyName")
private var _ContractEdit: ImageVector? = null
