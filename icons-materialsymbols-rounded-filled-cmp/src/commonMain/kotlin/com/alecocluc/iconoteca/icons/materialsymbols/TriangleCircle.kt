package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TriangleCircle: ImageVector
    get() {
        if (_TriangleCircle != null) {
            return _TriangleCircle!!
        }
        _TriangleCircle = ImageVector.Builder(
            name = "TriangleCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(305f, 613f)
                lineTo(654f, 613f)
                quadTo(671f, 613f, 680f, 598f)
                quadTo(689f, 583f, 680f, 568f)
                lineTo(506f, 278f)
                quadTo(497f, 264f, 480f, 264f)
                quadTo(463f, 264f, 454f, 278f)
                lineTo(279f, 568f)
                quadTo(270f, 583f, 279f, 598f)
                quadTo(288f, 613f, 305f, 613f)
                close()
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
            }
        }.build()
        return _TriangleCircle!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleCircle: ImageVector? = null
