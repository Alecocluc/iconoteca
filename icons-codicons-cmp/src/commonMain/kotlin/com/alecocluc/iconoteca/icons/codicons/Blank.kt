package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Blank: ImageVector
    get() {
        if (_Blank != null) {
            return _Blank!!
        }
        _Blank = ImageVector.Builder(
            name = "Blank",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {

        }.build()
        return _Blank!!
    }

@Suppress("ObjectPropertyName")
private var _Blank: ImageVector? = null
