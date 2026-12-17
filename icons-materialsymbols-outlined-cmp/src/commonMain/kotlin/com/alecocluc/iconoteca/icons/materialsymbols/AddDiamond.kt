package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddDiamond: ImageVector
    get() {
        if (_AddDiamond != null) {
            return _AddDiamond!!
        }
        _AddDiamond = ImageVector.Builder(
            name = "AddDiamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 637f)
                lineTo(510f, 637f)
                lineTo(510f, 511f)
                lineTo(637f, 511f)
                lineTo(637f, 451f)
                lineTo(510f, 451f)
                lineTo(510f, 324f)
                lineTo(450f, 324f)
                lineTo(450f, 451f)
                lineTo(324f, 451f)
                lineTo(324f, 511f)
                lineTo(450f, 511f)
                lineTo(450f, 637f)
                close()
                moveTo(480f, 880f)
                quadTo(469f, 880f, 458f, 875.5f)
                quadTo(447f, 871f, 438f, 863f)
                lineTo(98f, 523f)
                quadTo(90f, 514f, 85.5f, 503f)
                quadTo(81f, 492f, 81f, 481f)
                quadTo(81f, 470f, 85.5f, 458.5f)
                quadTo(90f, 447f, 98f, 439f)
                lineTo(438f, 98f)
                quadTo(447f, 89f, 458f, 85f)
                quadTo(469f, 81f, 480.5f, 81f)
                quadTo(492f, 81f, 503f, 85f)
                quadTo(514f, 89f, 522f, 98f)
                lineTo(863f, 439f)
                quadTo(872f, 447f, 876f, 458.5f)
                quadTo(880f, 470f, 880f, 481f)
                quadTo(880f, 492f, 876f, 503f)
                quadTo(872f, 514f, 863f, 523f)
                lineTo(522f, 863f)
                quadTo(513.89f, 871.13f, 502.84f, 875.57f)
                quadTo(491.79f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                lineTo(820f, 481f)
                lineTo(480f, 141f)
                lineTo(141f, 481f)
                lineTo(480f, 820f)
                close()
                moveTo(481f, 480f)
                close()
            }
        }.build()
        return _AddDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _AddDiamond: ImageVector? = null
