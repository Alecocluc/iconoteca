package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CustomTypography: ImageVector
    get() {
        if (_CustomTypography != null) {
            return _CustomTypography!!
        }
        _CustomTypography = ImageVector.Builder(
            name = "CustomTypography",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(452f, 880f)
                lineTo(452f, 660f)
                lineTo(512f, 660f)
                lineTo(512f, 740f)
                lineTo(840f, 740f)
                lineTo(840f, 800f)
                lineTo(512f, 800f)
                lineTo(512f, 880f)
                lineTo(452f, 880f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 740f)
                lineTo(392f, 740f)
                lineTo(392f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(264f, 560f)
                lineTo(331f, 560f)
                lineTo(376f, 436f)
                lineTo(585f, 436f)
                lineTo(630f, 560f)
                lineTo(696f, 560f)
                lineTo(512f, 80f)
                lineTo(447f, 80f)
                lineTo(264f, 560f)
                close()
                moveTo(397f, 381f)
                lineTo(479f, 151f)
                lineTo(481f, 151f)
                lineTo(563f, 381f)
                lineTo(397f, 381f)
                close()
            }
        }.build()
        return _CustomTypography!!
    }

@Suppress("ObjectPropertyName")
private var _CustomTypography: ImageVector? = null
