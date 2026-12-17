package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ThumbDown: ImageVector
    get() {
        if (_ThumbDown != null) {
            return _ThumbDown!!
        }
        _ThumbDown = ImageVector.Builder(
            name = "ThumbDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 632f)
                lineTo(40f, 462f)
                lineTo(188f, 120f)
                lineTo(706f, 120f)
                lineTo(706f, 632f)
                lineTo(428f, 920f)
                lineTo(370f, 875f)
                lineTo(422f, 632f)
                lineTo(40f, 632f)
                close()
                moveTo(766f, 632f)
                lineTo(766f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 632f)
                lineTo(766f, 632f)
                close()
            }
        }.build()
        return _ThumbDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDown: ImageVector? = null
