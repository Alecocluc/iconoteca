package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ScreenRotationUp: ImageVector
    get() {
        if (_ScreenRotationUp != null) {
            return _ScreenRotationUp!!
        }
        _ScreenRotationUp = ImageVector.Builder(
            name = "ScreenRotationUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(563f, 925f)
                lineTo(521f, 883f)
                lineTo(604f, 800f)
                lineTo(240f, 800f)
                lineTo(240f, 314f)
                lineTo(300f, 374f)
                lineTo(300f, 740f)
                lineTo(604f, 740f)
                lineTo(521f, 657f)
                lineTo(563f, 615f)
                lineTo(719f, 770f)
                lineTo(563f, 925f)
                close()
                moveTo(720f, 646f)
                lineTo(660f, 586f)
                lineTo(660f, 220f)
                lineTo(355f, 220f)
                lineTo(438f, 303f)
                lineTo(396f, 345f)
                lineTo(240f, 190f)
                lineTo(396f, 35f)
                lineTo(438f, 77f)
                lineTo(355f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 646f)
                close()
            }
        }.build()
        return _ScreenRotationUp!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenRotationUp: ImageVector? = null
