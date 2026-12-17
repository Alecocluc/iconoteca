package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.IceSkating: ImageVector
    get() {
        if (_IceSkating != null) {
            return _IceSkating!!
        }
        _IceSkating = ImageVector.Builder(
            name = "IceSkating",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 820f)
                lineTo(240f, 820f)
                lineTo(240f, 710f)
                lineTo(120f, 710f)
                lineTo(120f, 120f)
                lineTo(480f, 120f)
                lineTo(480f, 300f)
                quadTo(480f, 330.42f, 493.5f, 355.21f)
                quadTo(507f, 380f, 536f, 388f)
                lineTo(760f, 444f)
                lineTo(760f, 710f)
                lineTo(640f, 710f)
                lineTo(640f, 820f)
                lineTo(730f, 820f)
                quadTo(784.17f, 820f, 822.08f, 782.08f)
                quadTo(860f, 744.17f, 860f, 690f)
                lineTo(920f, 690f)
                quadTo(920f, 765f, 862.5f, 822.5f)
                quadTo(805f, 880f, 730f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(180f, 650f)
                lineTo(700f, 650f)
                lineTo(700f, 492f)
                lineTo(519f, 445f)
                quadTo(481f, 434f, 461.5f, 410.5f)
                quadTo(442f, 387f, 431f, 355f)
                lineTo(321f, 355f)
                lineTo(321f, 325f)
                lineTo(422f, 325f)
                quadTo(420f, 312f, 420f, 300.5f)
                lineTo(420f, 275f)
                lineTo(321f, 275f)
                lineTo(321f, 245f)
                lineTo(420f, 245f)
                lineTo(420f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 650f)
                close()
                moveTo(300f, 820f)
                lineTo(580f, 820f)
                lineTo(580f, 710f)
                lineTo(300f, 710f)
                lineTo(300f, 820f)
                close()
                moveTo(180f, 650f)
                close()
            }
        }.build()
        return _IceSkating!!
    }

@Suppress("ObjectPropertyName")
private var _IceSkating: ImageVector? = null
