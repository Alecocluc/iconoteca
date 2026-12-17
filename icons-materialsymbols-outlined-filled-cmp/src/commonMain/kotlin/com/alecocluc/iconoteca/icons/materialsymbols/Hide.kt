package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hide: ImageVector
    get() {
        if (_Hide != null) {
            return _Hide!!
        }
        _Hide = ImageVector.Builder(
            name = "Hide",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162f, 840f)
                lineTo(120f, 798f)
                lineTo(334f, 584f)
                lineTo(216f, 584f)
                lineTo(216f, 524f)
                lineTo(436f, 524f)
                lineTo(436f, 744f)
                lineTo(376f, 744f)
                lineTo(376f, 626f)
                lineTo(162f, 840f)
                close()
                moveTo(525f, 435f)
                lineTo(525f, 215f)
                lineTo(585f, 215f)
                lineTo(585f, 333f)
                lineTo(798f, 120f)
                lineTo(840f, 162f)
                lineTo(627f, 375f)
                lineTo(745f, 375f)
                lineTo(745f, 435f)
                lineTo(525f, 435f)
                close()
            }
        }.build()
        return _Hide!!
    }

@Suppress("ObjectPropertyName")
private var _Hide: ImageVector? = null
