package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EditDocument: ImageVector
    get() {
        if (_EditDocument != null) {
            return _EditDocument!!
        }
        _EditDocument = ImageVector.Builder(
            name = "EditDocument",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(560f, 80f)
                lineTo(800f, 320f)
                lineTo(800f, 433f)
                lineTo(500f, 732f)
                lineTo(500f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(823f, 495f)
                lineTo(945f, 617f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(823f, 656f)
                lineTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(785f, 618f)
                lineTo(823f, 656f)
                close()
                moveTo(520f, 360f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                lineTo(740f, 360f)
                lineTo(520f, 140f)
                lineTo(520f, 360f)
                close()
            }
        }.build()
        return _EditDocument!!
    }

@Suppress("ObjectPropertyName")
private var _EditDocument: ImageVector? = null
