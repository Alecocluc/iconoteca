package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Nearby: ImageVector
    get() {
        if (_Nearby != null) {
            return _Nearby!!
        }
        _Nearby = ImageVector.Builder(
            name = "Nearby",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 683f)
                lineTo(277f, 480f)
                lineTo(480f, 277f)
                lineTo(683f, 480f)
                lineTo(480f, 683f)
                close()
                moveTo(481f, 902f)
                lineTo(59f, 479f)
                lineTo(480f, 58f)
                lineTo(901f, 479f)
                lineTo(481f, 902f)
                close()
                moveTo(480f, 793f)
                lineTo(793f, 480f)
                lineTo(480f, 167f)
                lineTo(167f, 480f)
                lineTo(480f, 793f)
                close()
            }
        }.build()
        return _Nearby!!
    }

@Suppress("ObjectPropertyName")
private var _Nearby: ImageVector? = null
