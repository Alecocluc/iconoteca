package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SubdirectoryArrowRight: ImageVector
    get() {
        if (_SubdirectoryArrowRight != null) {
            return _SubdirectoryArrowRight!!
        }
        _SubdirectoryArrowRight = ImageVector.Builder(
            name = "SubdirectoryArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(566f, 840f)
                lineTo(523f, 797f)
                lineTo(685f, 635f)
                lineTo(200f, 635f)
                lineTo(200f, 160f)
                lineTo(260f, 160f)
                lineTo(260f, 575f)
                lineTo(686f, 575f)
                lineTo(524f, 413f)
                lineTo(567f, 370f)
                lineTo(800f, 603f)
                lineTo(566f, 840f)
                close()
            }
        }.build()
        return _SubdirectoryArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _SubdirectoryArrowRight: ImageVector? = null
