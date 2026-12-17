package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResizeWindow: ImageVector
    get() {
        if (_ResizeWindow != null) {
            return _ResizeWindow!!
        }
        _ResizeWindow = ImageVector.Builder(
            name = "ResizeWindow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(798f, 840f)
                lineTo(121f, 163f)
                lineTo(163f, 121f)
                lineTo(840f, 798f)
                lineTo(798f, 840f)
                close()
                moveTo(379f, 840f)
                lineTo(121f, 581f)
                lineTo(163f, 539f)
                lineTo(422f, 798f)
                lineTo(379f, 840f)
                close()
            }
        }.build()
        return _ResizeWindow!!
    }

@Suppress("ObjectPropertyName")
private var _ResizeWindow: ImageVector? = null
