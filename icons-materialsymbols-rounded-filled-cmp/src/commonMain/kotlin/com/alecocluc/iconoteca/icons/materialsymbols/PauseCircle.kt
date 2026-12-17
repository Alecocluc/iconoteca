package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PauseCircle: ImageVector
    get() {
        if (_PauseCircle != null) {
            return _PauseCircle!!
        }
        _PauseCircle = ImageVector.Builder(
            name = "PauseCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(421.5f, 631.37f)
                quadTo(430f, 622.75f, 430f, 610f)
                lineTo(430f, 350f)
                quadTo(430f, 337.25f, 421.32f, 328.62f)
                quadTo(412.65f, 320f, 399.82f, 320f)
                quadTo(387f, 320f, 378.5f, 328.62f)
                quadTo(370f, 337.25f, 370f, 350f)
                lineTo(370f, 610f)
                quadTo(370f, 622.75f, 378.68f, 631.37f)
                quadTo(387.35f, 640f, 400.18f, 640f)
                quadTo(413f, 640f, 421.5f, 631.37f)
                close()
                moveTo(581.5f, 631.37f)
                quadTo(590f, 622.75f, 590f, 610f)
                lineTo(590f, 350f)
                quadTo(590f, 337.25f, 581.32f, 328.62f)
                quadTo(572.65f, 320f, 559.82f, 320f)
                quadTo(547f, 320f, 538.5f, 328.62f)
                quadTo(530f, 337.25f, 530f, 350f)
                lineTo(530f, 610f)
                quadTo(530f, 622.75f, 538.68f, 631.37f)
                quadTo(547.35f, 640f, 560.18f, 640f)
                quadTo(573f, 640f, 581.5f, 631.37f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
            }
        }.build()
        return _PauseCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PauseCircle: ImageVector? = null
