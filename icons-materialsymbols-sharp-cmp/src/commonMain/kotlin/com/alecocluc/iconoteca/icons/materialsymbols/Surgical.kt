package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Surgical: ImageVector
    get() {
        if (_Surgical != null) {
            return _Surgical!!
        }
        _Surgical = ImageVector.Builder(
            name = "Surgical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(496f, 614f)
                lineTo(346f, 464f)
                lineTo(707f, 103f)
                lineTo(857f, 253f)
                lineTo(496f, 614f)
                close()
                moveTo(496f, 529f)
                lineTo(772f, 253f)
                lineTo(707f, 188f)
                lineTo(431f, 464f)
                lineTo(496f, 529f)
                close()
                moveTo(440f, 840f)
                lineTo(501f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(440f, 840f)
                close()
                moveTo(203f, 840f)
                quadTo(157f, 840f, 114.5f, 822f)
                quadTo(72f, 804f, 40f, 772f)
                lineTo(305f, 508f)
                lineTo(480f, 682f)
                lineTo(390f, 772f)
                quadTo(358f, 804f, 315.5f, 822f)
                quadTo(273f, 840f, 227f, 840f)
                lineTo(203f, 840f)
                close()
                moveTo(203f, 780f)
                lineTo(227f, 780f)
                quadTo(260.93f, 780f, 292.59f, 766.93f)
                quadTo(324.25f, 753.86f, 348f, 730f)
                lineTo(395f, 683f)
                lineTo(305f, 593f)
                lineTo(129f, 768f)
                quadTo(147f, 774f, 165.5f, 777f)
                quadTo(184f, 780f, 203f, 780f)
                close()
                moveTo(772f, 253f)
                lineTo(707f, 188f)
                lineTo(772f, 253f)
                close()
                moveTo(305f, 593f)
                close()
            }
        }.build()
        return _Surgical!!
    }

@Suppress("ObjectPropertyName")
private var _Surgical: ImageVector? = null
