package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RemoveFromQueue: ImageVector
    get() {
        if (_RemoveFromQueue != null) {
            return _RemoveFromQueue!!
        }
        _RemoveFromQueue = ImageVector.Builder(
            name = "RemoveFromQueue",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 467f)
                lineTo(640f, 467f)
                lineTo(640f, 407f)
                lineTo(320f, 407f)
                lineTo(320f, 467f)
                close()
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(80f, 760f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _RemoveFromQueue!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveFromQueue: ImageVector? = null
