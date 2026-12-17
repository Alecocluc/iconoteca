package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Doorbell: ImageVector
    get() {
        if (_Doorbell != null) {
            return _Doorbell!!
        }
        _Doorbell = ImageVector.Builder(
            name = "Doorbell",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(503f, 681.5f)
                quadTo(513f, 673f, 515f, 660f)
                lineTo(445f, 660f)
                quadTo(447f, 673f, 457f, 681.5f)
                quadTo(467f, 690f, 480f, 690f)
                quadTo(493f, 690f, 503f, 681.5f)
                close()
                moveTo(325f, 640f)
                lineTo(635f, 640f)
                lineTo(635f, 610f)
                lineTo(595f, 610f)
                lineTo(595f, 511f)
                quadTo(595f, 468.4f, 571f, 433.54f)
                quadTo(547f, 398.68f, 505f, 389f)
                lineTo(505f, 375f)
                quadTo(505f, 364.17f, 497.88f, 357.08f)
                quadTo(490.77f, 350f, 479.88f, 350f)
                quadTo(469f, 350f, 462f, 357.08f)
                quadTo(455f, 364.17f, 455f, 375f)
                lineTo(455f, 389f)
                quadTo(413f, 398.68f, 389f, 433.54f)
                quadTo(365f, 468.4f, 365f, 511f)
                lineTo(365f, 610f)
                lineTo(325f, 610f)
                lineTo(325f, 640f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 484f)
                close()
            }
        }.build()
        return _Doorbell!!
    }

@Suppress("ObjectPropertyName")
private var _Doorbell: ImageVector? = null
