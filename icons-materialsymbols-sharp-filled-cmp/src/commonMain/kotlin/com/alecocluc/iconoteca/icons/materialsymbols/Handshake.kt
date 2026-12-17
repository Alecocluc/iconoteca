package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Handshake: ImageVector
    get() {
        if (_Handshake != null) {
            return _Handshake!!
        }
        _Handshake = ImageVector.Builder(
            name = "Handshake",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(484f, 856f)
                lineTo(929f, 409f)
                lineTo(591f, 71f)
                lineTo(502f, 160f)
                lineTo(737f, 395f)
                lineTo(630f, 501f)
                lineTo(445f, 316f)
                lineTo(193f, 566f)
                lineTo(250f, 623f)
                lineTo(463f, 410f)
                lineTo(485f, 431f)
                lineTo(272f, 644f)
                lineTo(328f, 700f)
                lineTo(541f, 488f)
                lineTo(562f, 509f)
                lineTo(348f, 722f)
                lineTo(405f, 779f)
                lineTo(619f, 565f)
                lineTo(640f, 586f)
                lineTo(427f, 799f)
                lineTo(484f, 856f)
                close()
                moveTo(169f, 548f)
                lineTo(444f, 273f)
                lineTo(630f, 459f)
                lineTo(694f, 395f)
                lineTo(369f, 70f)
                lineTo(30f, 409f)
                lineTo(169f, 548f)
                close()
            }
        }.build()
        return _Handshake!!
    }

@Suppress("ObjectPropertyName")
private var _Handshake: ImageVector? = null
