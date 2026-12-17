package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WbShade: ImageVector
    get() {
        if (_WbShade != null) {
            return _WbShade!!
        }
        _WbShade = ImageVector.Builder(
            name = "WbShade",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 800f)
                lineTo(540f, 548f)
                lineTo(540f, 497f)
                quadTo(540f, 487f, 549.5f, 483.5f)
                quadTo(559f, 480f, 566f, 487f)
                lineTo(853f, 774f)
                quadTo(860f, 781f, 856.5f, 790.5f)
                quadTo(853f, 800f, 843f, 800f)
                lineTo(792f, 800f)
                close()
                moveTo(540f, 770f)
                lineTo(540f, 623f)
                lineTo(717f, 800f)
                lineTo(570f, 800f)
                quadTo(557f, 800f, 548.5f, 791.5f)
                quadTo(540f, 783f, 540f, 770f)
                close()
                moveTo(140f, 770f)
                lineTo(140f, 390f)
                lineTo(116f, 390f)
                quadTo(106f, 390f, 102.5f, 380.5f)
                quadTo(99f, 371f, 106f, 364f)
                lineTo(289f, 181f)
                quadTo(298f, 172f, 310f, 172f)
                quadTo(322f, 172f, 331f, 181f)
                lineTo(514f, 364f)
                quadTo(521f, 371f, 517.5f, 380.5f)
                quadTo(514f, 390f, 504f, 390f)
                lineTo(480f, 390f)
                lineTo(480f, 770f)
                quadTo(480f, 783f, 471.5f, 791.5f)
                quadTo(463f, 800f, 450f, 800f)
                lineTo(170f, 800f)
                quadTo(157f, 800f, 148.5f, 791.5f)
                quadTo(140f, 783f, 140f, 770f)
                close()
                moveTo(270f, 545f)
                lineTo(350f, 545f)
                lineTo(350f, 390f)
                lineTo(270f, 390f)
                lineTo(270f, 545f)
                close()
            }
        }.build()
        return _WbShade!!
    }

@Suppress("ObjectPropertyName")
private var _WbShade: ImageVector? = null
