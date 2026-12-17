package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.OpenJam: ImageVector
    get() {
        if (_OpenJam != null) {
            return _OpenJam!!
        }
        _OpenJam = ImageVector.Builder(
            name = "OpenJam",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 840f)
                lineTo(720f, 840f)
                lineTo(720f, 780f)
                lineTo(510f, 780f)
                lineTo(510f, 441f)
                lineTo(588f, 519f)
                lineTo(634f, 473f)
                lineTo(480f, 319f)
                lineTo(326f, 473f)
                lineTo(372f, 519f)
                lineTo(450f, 441f)
                lineTo(450f, 780f)
                lineTo(240f, 780f)
                lineTo(240f, 840f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(140f, 632f)
                quadTo(116f, 632f, 98f, 614f)
                quadTo(80f, 596f, 80f, 572f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 572f)
                quadTo(880f, 596f, 862f, 614f)
                quadTo(844f, 632f, 820f, 632f)
                lineTo(610f, 632f)
                lineTo(610f, 572f)
                lineTo(820f, 572f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 572f)
                lineTo(350f, 572f)
                lineTo(350f, 632f)
                lineTo(140f, 632f)
                close()
            }
        }.build()
        return _OpenJam!!
    }

@Suppress("ObjectPropertyName")
private var _OpenJam: ImageVector? = null
