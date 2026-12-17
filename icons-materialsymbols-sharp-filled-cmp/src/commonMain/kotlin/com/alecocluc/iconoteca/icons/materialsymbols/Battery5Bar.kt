package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Battery5Bar: ImageVector
    get() {
        if (_Battery5Bar != null) {
            return _Battery5Bar!!
        }
        _Battery5Bar = ImageVector.Builder(
            name = "Battery5Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 880f)
                lineTo(280f, 144f)
                lineTo(400f, 144f)
                lineTo(400f, 80f)
                lineTo(560f, 80f)
                lineTo(560f, 144f)
                lineTo(680f, 144f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(340f, 380f)
                lineTo(620f, 380f)
                lineTo(620f, 204f)
                lineTo(340f, 204f)
                lineTo(340f, 380f)
                close()
            }
        }.build()
        return _Battery5Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Battery5Bar: ImageVector? = null
