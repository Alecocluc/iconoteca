package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Colors: ImageVector
    get() {
        if (_Colors != null) {
            return _Colors!!
        }
        _Colors = ImageVector.Builder(
            name = "Colors",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(391f, 864f)
                lineTo(56f, 529f)
                lineTo(348f, 237f)
                lineTo(234f, 123f)
                lineTo(277f, 80f)
                lineTo(725f, 530f)
                lineTo(391f, 864f)
                close()
                moveTo(391f, 280f)
                lineTo(141f, 530f)
                lineTo(641f, 530f)
                lineTo(391f, 280f)
                close()
                moveTo(800f, 840f)
                quadTo(766f, 840f, 743f, 817f)
                quadTo(720f, 794f, 720f, 760f)
                quadTo(720f, 734f, 730f, 710.5f)
                quadTo(740f, 687f, 756f, 667f)
                lineTo(800f, 610f)
                lineTo(844f, 667f)
                quadTo(859f, 687f, 869.5f, 710.5f)
                quadTo(880f, 734f, 880f, 760f)
                quadTo(880f, 794f, 856.5f, 817f)
                quadTo(833f, 840f, 800f, 840f)
                close()
            }
        }.build()
        return _Colors!!
    }

@Suppress("ObjectPropertyName")
private var _Colors: ImageVector? = null
