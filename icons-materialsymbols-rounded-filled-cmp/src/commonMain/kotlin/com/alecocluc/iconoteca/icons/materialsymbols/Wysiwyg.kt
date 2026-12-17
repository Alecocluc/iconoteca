package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Wysiwyg: ImageVector
    get() {
        if (_Wysiwyg != null) {
            return _Wysiwyg!!
        }
        _Wysiwyg = ImageVector.Builder(
            name = "Wysiwyg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 780f)
                close()
                moveTo(310f, 470f)
                quadTo(297.25f, 470f, 288.63f, 461.32f)
                quadTo(280f, 452.65f, 280f, 439.82f)
                quadTo(280f, 427f, 288.63f, 418.5f)
                quadTo(297.25f, 410f, 310f, 410f)
                lineTo(640f, 410f)
                quadTo(652.75f, 410f, 661.38f, 418.68f)
                quadTo(670f, 427.35f, 670f, 440.18f)
                quadTo(670f, 453f, 661.38f, 461.5f)
                quadTo(652.75f, 470f, 640f, 470f)
                lineTo(310f, 470f)
                close()
                moveTo(310f, 630f)
                quadTo(297.25f, 630f, 288.63f, 621.32f)
                quadTo(280f, 612.65f, 280f, 599.82f)
                quadTo(280f, 587f, 288.63f, 578.5f)
                quadTo(297.25f, 570f, 310f, 570f)
                lineTo(480f, 570f)
                quadTo(492.75f, 570f, 501.38f, 578.68f)
                quadTo(510f, 587.35f, 510f, 600.18f)
                quadTo(510f, 613f, 501.38f, 621.5f)
                quadTo(492.75f, 630f, 480f, 630f)
                lineTo(310f, 630f)
                close()
            }
        }.build()
        return _Wysiwyg!!
    }

@Suppress("ObjectPropertyName")
private var _Wysiwyg: ImageVector? = null
