package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AddToQueue: ImageVector
    get() {
        if (_AddToQueue != null) {
            return _AddToQueue!!
        }
        _AddToQueue = ImageVector.Builder(
            name = "AddToQueue",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 600f)
                lineTo(510f, 600f)
                lineTo(510f, 470f)
                lineTo(640f, 470f)
                lineTo(640f, 410f)
                lineTo(510f, 410f)
                lineTo(510f, 280f)
                lineTo(450f, 280f)
                lineTo(450f, 410f)
                lineTo(320f, 410f)
                lineTo(320f, 470f)
                lineTo(450f, 470f)
                lineTo(450f, 600f)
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
        return _AddToQueue!!
    }

@Suppress("ObjectPropertyName")
private var _AddToQueue: ImageVector? = null
