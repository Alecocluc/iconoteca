package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Chair: ImageVector
    get() {
        if (_Chair != null) {
            return _Chair!!
        }
        _Chair = ImageVector.Builder(
            name = "Chair",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(163f, 840f)
                lineTo(163f, 768f)
                lineTo(40f, 768f)
                lineTo(40f, 370f)
                lineTo(188f, 370f)
                lineTo(188f, 590f)
                lineTo(772f, 590f)
                lineTo(772f, 370f)
                lineTo(920f, 370f)
                lineTo(920f, 768f)
                lineTo(797f, 768f)
                lineTo(797f, 840f)
                lineTo(737f, 840f)
                lineTo(737f, 768f)
                lineTo(223f, 768f)
                lineTo(223f, 840f)
                lineTo(163f, 840f)
                close()
                moveTo(248f, 530f)
                lineTo(248f, 310f)
                lineTo(144f, 310f)
                lineTo(144f, 120f)
                lineTo(816f, 120f)
                lineTo(816f, 310f)
                lineTo(712f, 310f)
                lineTo(712f, 530f)
                lineTo(248f, 530f)
                close()
            }
        }.build()
        return _Chair!!
    }

@Suppress("ObjectPropertyName")
private var _Chair: ImageVector? = null
