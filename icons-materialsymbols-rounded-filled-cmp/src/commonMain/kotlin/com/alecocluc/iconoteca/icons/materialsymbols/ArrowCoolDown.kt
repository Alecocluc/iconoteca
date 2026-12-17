package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowCoolDown: ImageVector
    get() {
        if (_ArrowCoolDown != null) {
            return _ArrowCoolDown!!
        }
        _ArrowCoolDown = ImageVector.Builder(
            name = "ArrowCoolDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(469f, 875f)
                quadTo(464f, 873f, 459f, 868f)
                lineTo(221f, 630f)
                quadTo(212f, 621f, 212f, 609f)
                quadTo(212f, 597f, 221f, 588f)
                quadTo(230f, 579f, 242f, 579f)
                quadTo(254f, 579f, 263f, 588f)
                lineTo(450f, 775f)
                lineTo(450f, 499f)
                quadTo(450f, 486f, 458.5f, 477.5f)
                quadTo(467f, 469f, 480f, 469f)
                quadTo(493f, 469f, 501.5f, 477.5f)
                quadTo(510f, 486f, 510f, 499f)
                lineTo(510f, 775f)
                lineTo(697f, 588f)
                quadTo(706f, 579f, 718f, 579f)
                quadTo(730f, 579f, 739f, 588f)
                quadTo(748f, 597f, 748f, 609f)
                quadTo(748f, 621f, 739f, 630f)
                lineTo(501f, 868f)
                quadTo(496f, 873f, 491f, 875f)
                quadTo(486f, 877f, 480f, 877f)
                quadTo(474f, 877f, 469f, 875f)
                close()
                moveTo(458.5f, 400.5f)
                quadTo(450f, 392f, 450f, 379f)
                lineTo(450f, 299f)
                quadTo(450f, 286f, 458.5f, 277.5f)
                quadTo(467f, 269f, 480f, 269f)
                quadTo(493f, 269f, 501.5f, 277.5f)
                quadTo(510f, 286f, 510f, 299f)
                lineTo(510f, 380f)
                quadTo(510f, 393f, 501.5f, 401f)
                quadTo(493f, 409f, 480f, 409f)
                quadTo(467f, 409f, 458.5f, 400.5f)
                close()
                moveTo(458.5f, 200.5f)
                quadTo(450f, 192f, 450f, 179f)
                lineTo(450f, 119f)
                quadTo(450f, 106f, 458.5f, 97.5f)
                quadTo(467f, 89f, 480f, 89f)
                quadTo(493f, 89f, 501.5f, 97.5f)
                quadTo(510f, 106f, 510f, 119f)
                lineTo(510f, 180f)
                quadTo(510f, 193f, 501.5f, 201f)
                quadTo(493f, 209f, 480f, 209f)
                quadTo(467f, 209f, 458.5f, 200.5f)
                close()
            }
        }.build()
        return _ArrowCoolDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCoolDown: ImageVector? = null
