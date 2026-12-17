package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Key: ImageVector
    get() {
        if (_Key != null) {
            return _Key!!
        }
        _Key = ImageVector.Builder(
            name = "Key",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188.5f, 571.5f)
                quadTo(151f, 534f, 151f, 480f)
                quadTo(151f, 426f, 188.5f, 388.5f)
                quadTo(226f, 351f, 280f, 351f)
                quadTo(334f, 351f, 371.5f, 388.5f)
                quadTo(409f, 426f, 409f, 480f)
                quadTo(409f, 534f, 371.5f, 571.5f)
                quadTo(334f, 609f, 280f, 609f)
                quadTo(226f, 609f, 188.5f, 571.5f)
                close()
                moveTo(280f, 720f)
                quadTo(361f, 720f, 422.5f, 674f)
                quadTo(484f, 628f, 503f, 553f)
                lineTo(535f, 553f)
                lineTo(585f, 603f)
                quadTo(590f, 608f, 595f, 610f)
                quadTo(600f, 612f, 606f, 612f)
                quadTo(612f, 612f, 617f, 610f)
                quadTo(622f, 608f, 627f, 603f)
                lineTo(690f, 540f)
                lineTo(753f, 603f)
                quadTo(758f, 608f, 763f, 610f)
                quadTo(768f, 612f, 774f, 612f)
                quadTo(780f, 612f, 785f, 610f)
                quadTo(790f, 608f, 795f, 603f)
                lineTo(899f, 499f)
                quadTo(904f, 494f, 906f, 489f)
                quadTo(908f, 484f, 908f, 478f)
                quadTo(908f, 472f, 906f, 467f)
                quadTo(904f, 462f, 899f, 457f)
                lineTo(856f, 414f)
                quadTo(851f, 409f, 846f, 407f)
                quadTo(841f, 405f, 835f, 405f)
                lineTo(503f, 405f)
                quadTo(480f, 333f, 422.5f, 286.5f)
                quadTo(365f, 240f, 280f, 240f)
                quadTo(180f, 240f, 110f, 310f)
                quadTo(40f, 380f, 40f, 480f)
                quadTo(40f, 580f, 110f, 650f)
                quadTo(180f, 720f, 280f, 720f)
                close()
            }
        }.build()
        return _Key!!
    }

@Suppress("ObjectPropertyName")
private var _Key: ImageVector? = null
