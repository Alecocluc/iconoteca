package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextRotateVertical: ImageVector
    get() {
        if (_TextRotateVertical != null) {
            return _TextRotateVertical!!
        }
        _TextRotateVertical = ImageVector.Builder(
            name = "TextRotateVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(456f, 640f)
                lineTo(621f, 200f)
                lineTo(679f, 200f)
                lineTo(844f, 640f)
                lineTo(789f, 640f)
                lineTo(745f, 518f)
                lineTo(555f, 518f)
                lineTo(511f, 640f)
                lineTo(456f, 640f)
                close()
                moveTo(570f, 474f)
                lineTo(730f, 474f)
                lineTo(652f, 252f)
                lineTo(648f, 252f)
                lineTo(570f, 474f)
                close()
                moveTo(226f, 800f)
                lineTo(100f, 674f)
                lineTo(142f, 632f)
                lineTo(196f, 683f)
                lineTo(196f, 120f)
                lineTo(256f, 120f)
                lineTo(256f, 683f)
                lineTo(310f, 632f)
                lineTo(352f, 674f)
                lineTo(226f, 800f)
                close()
            }
        }.build()
        return _TextRotateVertical!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateVertical: ImageVector? = null
