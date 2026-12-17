package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Monitor: ImageVector
    get() {
        if (_Monitor != null) {
            return _Monitor!!
        }
        _Monitor = ImageVector.Builder(
            name = "Monitor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(652f, 720f)
                lineTo(691f, 758f)
                quadTo(696f, 763f, 698f, 768.54f)
                quadTo(700f, 774.09f, 700f, 780f)
                lineTo(700f, 810f)
                quadTo(700f, 822.75f, 691.38f, 831.37f)
                quadTo(682.75f, 840f, 670f, 840f)
                lineTo(290f, 840f)
                quadTo(277.25f, 840f, 268.63f, 831.37f)
                quadTo(260f, 822.75f, 260f, 810f)
                lineTo(260f, 779f)
                quadTo(260f, 773.43f, 262f, 768.22f)
                quadTo(264f, 763f, 269f, 758f)
                lineTo(307f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _Monitor!!
    }

@Suppress("ObjectPropertyName")
private var _Monitor: ImageVector? = null
