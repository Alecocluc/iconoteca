package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaylistAddCircle: ImageVector
    get() {
        if (_PlaylistAddCircle != null) {
            return _PlaylistAddCircle!!
        }
        _PlaylistAddCircle = ImageVector.Builder(
            name = "PlaylistAddCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(610f, 670f)
                lineTo(670f, 670f)
                lineTo(670f, 590f)
                lineTo(750f, 590f)
                lineTo(750f, 530f)
                lineTo(670f, 530f)
                lineTo(670f, 450f)
                lineTo(610f, 450f)
                lineTo(610f, 530f)
                lineTo(530f, 530f)
                lineTo(530f, 590f)
                lineTo(610f, 590f)
                lineTo(610f, 670f)
                close()
                moveTo(290f, 600f)
                lineTo(390f, 600f)
                lineTo(390f, 530f)
                lineTo(290f, 530f)
                lineTo(290f, 600f)
                close()
                moveTo(290f, 470f)
                lineTo(550f, 470f)
                lineTo(550f, 410f)
                lineTo(290f, 410f)
                lineTo(290f, 470f)
                close()
                moveTo(290f, 350f)
                lineTo(550f, 350f)
                lineTo(550f, 290f)
                lineTo(290f, 290f)
                lineTo(290f, 350f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
            }
        }.build()
        return _PlaylistAddCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistAddCircle: ImageVector? = null
