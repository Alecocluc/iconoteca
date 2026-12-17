package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardArrowRight: ImageVector
    get() {
        if (_KeyboardArrowRight != null) {
            return _KeyboardArrowRight!!
        }
        _KeyboardArrowRight = ImageVector.Builder(
            name = "KeyboardArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(530f, 479f)
                lineTo(332f, 281f)
                lineTo(375f, 238f)
                lineTo(616f, 479f)
                lineTo(375f, 720f)
                lineTo(332f, 677f)
                lineTo(530f, 479f)
                close()
            }
        }.build()
        return _KeyboardArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowRight: ImageVector? = null
