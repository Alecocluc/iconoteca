package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CheckIndeterminateSmall: ImageVector
    get() {
        if (_CheckIndeterminateSmall != null) {
            return _CheckIndeterminateSmall!!
        }
        _CheckIndeterminateSmall = ImageVector.Builder(
            name = "CheckIndeterminateSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 510f)
                quadTo(257.25f, 510f, 248.63f, 501.32f)
                quadTo(240f, 492.65f, 240f, 479.82f)
                quadTo(240f, 467f, 248.63f, 458.5f)
                quadTo(257.25f, 450f, 270f, 450f)
                lineTo(690f, 450f)
                quadTo(702.75f, 450f, 711.38f, 458.68f)
                quadTo(720f, 467.35f, 720f, 480.18f)
                quadTo(720f, 493f, 711.38f, 501.5f)
                quadTo(702.75f, 510f, 690f, 510f)
                lineTo(270f, 510f)
                close()
            }
        }.build()
        return _CheckIndeterminateSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CheckIndeterminateSmall: ImageVector? = null
