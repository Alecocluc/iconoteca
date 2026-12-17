package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlayForWork: ImageVector
    get() {
        if (_PlayForWork != null) {
            return _PlayForWork!!
        }
        _PlayForWork = ImageVector.Builder(
            name = "PlayForWork",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311f, 734.5f)
                quadTo(240f, 669f, 240f, 572f)
                lineTo(300f, 572f)
                quadTo(300f, 644f, 353.5f, 692f)
                quadTo(407f, 740f, 480f, 740f)
                quadTo(553f, 740f, 606.5f, 692f)
                quadTo(660f, 644f, 660f, 572f)
                lineTo(720f, 572f)
                quadTo(720f, 669f, 649f, 734.5f)
                quadTo(578f, 800f, 480f, 800f)
                quadTo(382f, 800f, 311f, 734.5f)
                close()
                moveTo(477f, 602f)
                lineTo(316f, 441f)
                lineTo(358f, 398f)
                lineTo(447f, 487f)
                lineTo(447f, 202f)
                lineTo(507f, 202f)
                lineTo(507f, 486f)
                lineTo(595f, 398f)
                lineTo(638f, 441f)
                lineTo(477f, 602f)
                close()
            }
        }.build()
        return _PlayForWork!!
    }

@Suppress("ObjectPropertyName")
private var _PlayForWork: ImageVector? = null
