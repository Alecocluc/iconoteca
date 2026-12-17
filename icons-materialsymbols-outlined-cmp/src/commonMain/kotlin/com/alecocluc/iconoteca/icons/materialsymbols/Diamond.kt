package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(80f, 360f)
                lineTo(200f, 120f)
                lineTo(760f, 120f)
                lineTo(880f, 360f)
                lineTo(480f, 840f)
                close()
                moveTo(368f, 330f)
                lineTo(592f, 330f)
                lineTo(517f, 180f)
                lineTo(443f, 180f)
                lineTo(368f, 330f)
                close()
                moveTo(450f, 711f)
                lineTo(450f, 390f)
                lineTo(183f, 390f)
                lineTo(450f, 711f)
                close()
                moveTo(510f, 711f)
                lineTo(777f, 390f)
                lineTo(510f, 390f)
                lineTo(510f, 711f)
                close()
                moveTo(659f, 330f)
                lineTo(795f, 330f)
                lineTo(720f, 180f)
                lineTo(584f, 180f)
                lineTo(659f, 330f)
                close()
                moveTo(165f, 330f)
                lineTo(301f, 330f)
                lineTo(376f, 180f)
                lineTo(240f, 180f)
                lineTo(165f, 330f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
