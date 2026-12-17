package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BackgroundGridSmall: ImageVector
    get() {
        if (_BackgroundGridSmall != null) {
            return _BackgroundGridSmall!!
        }
        _BackgroundGridSmall = ImageVector.Builder(
            name = "BackgroundGridSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                lineTo(255f, 840f)
                lineTo(255f, 705f)
                lineTo(120f, 705f)
                lineTo(120f, 780f)
                quadTo(120f, 804.75f, 137.63f, 822.37f)
                quadTo(155.25f, 840f, 180f, 840f)
                close()
                moveTo(315f, 840f)
                lineTo(450f, 840f)
                lineTo(450f, 705f)
                lineTo(315f, 705f)
                lineTo(315f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(645f, 840f)
                lineTo(645f, 705f)
                lineTo(510f, 705f)
                lineTo(510f, 840f)
                close()
                moveTo(705f, 840f)
                lineTo(780f, 840f)
                quadTo(804.75f, 840f, 822.38f, 822.37f)
                quadTo(840f, 804.75f, 840f, 780f)
                lineTo(840f, 705f)
                lineTo(705f, 705f)
                lineTo(705f, 840f)
                close()
                moveTo(120f, 255f)
                lineTo(255f, 255f)
                lineTo(255f, 120f)
                lineTo(180f, 120f)
                quadTo(155.25f, 120f, 137.63f, 137.62f)
                quadTo(120f, 155.25f, 120f, 180f)
                lineTo(120f, 255f)
                close()
                moveTo(120f, 450f)
                lineTo(255f, 450f)
                lineTo(255f, 315f)
                lineTo(120f, 315f)
                lineTo(120f, 450f)
                close()
                moveTo(120f, 645f)
                lineTo(255f, 645f)
                lineTo(255f, 510f)
                lineTo(120f, 510f)
                lineTo(120f, 645f)
                close()
                moveTo(315f, 255f)
                lineTo(450f, 255f)
                lineTo(450f, 120f)
                lineTo(315f, 120f)
                lineTo(315f, 255f)
                close()
                moveTo(315f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 315f)
                lineTo(315f, 315f)
                lineTo(315f, 450f)
                close()
                moveTo(315f, 645f)
                lineTo(450f, 645f)
                lineTo(450f, 510f)
                lineTo(315f, 510f)
                lineTo(315f, 645f)
                close()
                moveTo(510f, 255f)
                lineTo(645f, 255f)
                lineTo(645f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 255f)
                close()
                moveTo(510f, 450f)
                lineTo(645f, 450f)
                lineTo(645f, 315f)
                lineTo(510f, 315f)
                lineTo(510f, 450f)
                close()
                moveTo(510f, 645f)
                lineTo(645f, 645f)
                lineTo(645f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 645f)
                close()
                moveTo(705f, 255f)
                lineTo(840f, 255f)
                lineTo(840f, 180f)
                quadTo(840f, 155.25f, 822.38f, 137.62f)
                quadTo(804.75f, 120f, 780f, 120f)
                lineTo(705f, 120f)
                lineTo(705f, 255f)
                close()
                moveTo(705f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 315f)
                lineTo(705f, 315f)
                lineTo(705f, 450f)
                close()
                moveTo(705f, 645f)
                lineTo(840f, 645f)
                lineTo(840f, 510f)
                lineTo(705f, 510f)
                lineTo(705f, 645f)
                close()
            }
        }.build()
        return _BackgroundGridSmall!!
    }

@Suppress("ObjectPropertyName")
private var _BackgroundGridSmall: ImageVector? = null
