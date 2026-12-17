package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CallReceived: ImageVector
    get() {
        if (_CallReceived != null) {
            return _CallReceived!!
        }
        _CallReceived = ImageVector.Builder(
            name = "CallReceived",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                lineTo(200f, 364f)
                lineTo(260f, 364f)
                lineTo(260f, 658f)
                lineTo(758f, 160f)
                lineTo(800f, 202f)
                lineTo(302f, 700f)
                lineTo(596f, 700f)
                lineTo(596f, 760f)
                lineTo(200f, 760f)
                close()
            }
        }.build()
        return _CallReceived!!
    }

@Suppress("ObjectPropertyName")
private var _CallReceived: ImageVector? = null
