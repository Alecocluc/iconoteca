package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DragHandle: ImageVector
    get() {
        if (_DragHandle != null) {
            return _DragHandle!!
        }
        _DragHandle = ImageVector.Builder(
            name = "DragHandle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 570f)
                quadTo(177.25f, 570f, 168.63f, 561.32f)
                quadTo(160f, 552.65f, 160f, 539.82f)
                quadTo(160f, 527f, 168.63f, 518.5f)
                quadTo(177.25f, 510f, 190f, 510f)
                lineTo(770f, 510f)
                quadTo(782.75f, 510f, 791.38f, 518.68f)
                quadTo(800f, 527.35f, 800f, 540.18f)
                quadTo(800f, 553f, 791.38f, 561.5f)
                quadTo(782.75f, 570f, 770f, 570f)
                lineTo(190f, 570f)
                close()
                moveTo(190f, 450f)
                quadTo(177.25f, 450f, 168.63f, 441.32f)
                quadTo(160f, 432.65f, 160f, 419.82f)
                quadTo(160f, 407f, 168.63f, 398.5f)
                quadTo(177.25f, 390f, 190f, 390f)
                lineTo(770f, 390f)
                quadTo(782.75f, 390f, 791.38f, 398.68f)
                quadTo(800f, 407.35f, 800f, 420.18f)
                quadTo(800f, 433f, 791.38f, 441.5f)
                quadTo(782.75f, 450f, 770f, 450f)
                lineTo(190f, 450f)
                close()
            }
        }.build()
        return _DragHandle!!
    }

@Suppress("ObjectPropertyName")
private var _DragHandle: ImageVector? = null
