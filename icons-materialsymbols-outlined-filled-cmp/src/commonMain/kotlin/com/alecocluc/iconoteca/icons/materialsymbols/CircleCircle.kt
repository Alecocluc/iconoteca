package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CircleCircle: ImageVector
    get() {
        if (_CircleCircle != null) {
            return _CircleCircle!!
        }
        _CircleCircle = ImageVector.Builder(
            name = "CircleCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(617.5f, 617.95f)
                quadTo(674f, 560.89f, 674f, 479.95f)
                quadTo(674f, 399f, 617.5f, 342.5f)
                quadTo(561f, 286f, 480.05f, 286f)
                quadTo(399.11f, 286f, 342.05f, 342.5f)
                quadTo(285f, 399f, 285f, 479.95f)
                quadTo(285f, 560.89f, 342.05f, 617.95f)
                quadTo(399.11f, 675f, 480.05f, 675f)
                quadTo(561f, 675f, 617.5f, 617.95f)
                close()
            }
        }.build()
        return _CircleCircle!!
    }

@Suppress("ObjectPropertyName")
private var _CircleCircle: ImageVector? = null
