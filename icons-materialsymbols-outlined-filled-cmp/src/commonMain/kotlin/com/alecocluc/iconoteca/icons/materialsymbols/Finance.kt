package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Finance: ImageVector
    get() {
        if (_Finance != null) {
            return _Finance!!
        }
        _Finance = ImageVector.Builder(
            name = "Finance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(255f, 705f)
                lineTo(255f, 371f)
                lineTo(374f, 371f)
                lineTo(374f, 705f)
                lineTo(255f, 705f)
                close()
                moveTo(453f, 705f)
                lineTo(453f, 165f)
                lineTo(572f, 165f)
                lineTo(572f, 705f)
                lineTo(453f, 705f)
                close()
                moveTo(647f, 705f)
                lineTo(647f, 535f)
                lineTo(766f, 535f)
                lineTo(766f, 705f)
                lineTo(647f, 705f)
                close()
            }
        }.build()
        return _Finance!!
    }

@Suppress("ObjectPropertyName")
private var _Finance: ImageVector? = null
