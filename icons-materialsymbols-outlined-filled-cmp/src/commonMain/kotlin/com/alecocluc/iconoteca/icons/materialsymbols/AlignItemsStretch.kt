package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignItemsStretch: ImageVector
    get() {
        if (_AlignItemsStretch != null) {
            return _AlignItemsStretch!!
        }
        _AlignItemsStretch = ImageVector.Builder(
            name = "AlignItemsStretch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 710f)
                lineTo(290f, 250f)
                lineTo(390f, 250f)
                lineTo(390f, 710f)
                lineTo(290f, 710f)
                close()
                moveTo(570f, 710f)
                lineTo(570f, 250f)
                lineTo(670f, 250f)
                lineTo(670f, 710f)
                lineTo(570f, 710f)
                close()
                moveTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(80f, 140f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(880f, 820f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _AlignItemsStretch!!
    }

@Suppress("ObjectPropertyName")
private var _AlignItemsStretch: ImageVector? = null
