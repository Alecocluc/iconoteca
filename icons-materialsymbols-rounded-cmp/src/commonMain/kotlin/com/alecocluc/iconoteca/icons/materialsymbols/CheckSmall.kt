package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CheckSmall: ImageVector
    get() {
        if (_CheckSmall != null) {
            return _CheckSmall!!
        }
        _CheckSmall = ImageVector.Builder(
            name = "CheckSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 558f)
                lineTo(650f, 308f)
                quadTo(659f, 299f, 671f, 299f)
                quadTo(683f, 299f, 692f, 308f)
                quadTo(701f, 317f, 701f, 329f)
                quadTo(701f, 341f, 692f, 350f)
                lineTo(421f, 621f)
                quadTo(412f, 630f, 400f, 630f)
                quadTo(388f, 630f, 379f, 621f)
                lineTo(268f, 510f)
                quadTo(259f, 501f, 259f, 489f)
                quadTo(259f, 477f, 268f, 468f)
                quadTo(277f, 459f, 289f, 459f)
                quadTo(301f, 459f, 310f, 468f)
                lineTo(400f, 558f)
                close()
            }
        }.build()
        return _CheckSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSmall: ImageVector? = null
