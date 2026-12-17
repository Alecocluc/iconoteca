package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextRotationDown: ImageVector
    get() {
        if (_TextRotationDown != null) {
            return _TextRotationDown!!
        }
        _TextRotationDown = ImageVector.Builder(
            name = "TextRotationDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226f, 840f)
                lineTo(100f, 716f)
                lineTo(144f, 674f)
                lineTo(196f, 726f)
                lineTo(196f, 160f)
                lineTo(256f, 160f)
                lineTo(256f, 726f)
                lineTo(308f, 674f)
                lineTo(350f, 716f)
                lineTo(226f, 840f)
                close()
                moveTo(400f, 677f)
                lineTo(400f, 622f)
                lineTo(508f, 583f)
                lineTo(508f, 377f)
                lineTo(400f, 338f)
                lineTo(400f, 283f)
                lineTo(840f, 447f)
                lineTo(840f, 513f)
                lineTo(400f, 677f)
                close()
                moveTo(555f, 566f)
                lineTo(788f, 482f)
                lineTo(788f, 478f)
                lineTo(555f, 394f)
                lineTo(555f, 566f)
                close()
            }
        }.build()
        return _TextRotationDown!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationDown: ImageVector? = null
