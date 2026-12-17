package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PlayDisabled: ImageVector
    get() {
        if (_PlayDisabled != null) {
            return _PlayDisabled!!
        }
        _PlayDisabled = ImageVector.Builder(
            name = "PlayDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(635f, 564f)
                lineTo(592f, 521f)
                lineTo(661f, 477f)
                lineTo(332f, 252f)
                lineTo(332f, 235f)
                quadTo(332f, 217f, 347.5f, 208.5f)
                quadTo(363f, 200f, 378f, 210f)
                lineTo(732f, 452f)
                quadTo(746f, 461f, 746f, 477f)
                quadTo(746f, 493f, 732f, 502f)
                lineTo(635f, 564f)
                close()
                moveTo(772f, 870f)
                lineTo(532f, 630f)
                lineTo(378f, 728f)
                quadTo(363f, 738f, 347.5f, 729f)
                quadTo(332f, 720f, 332f, 702f)
                lineTo(332f, 430f)
                lineTo(91f, 188f)
                quadTo(82f, 179f, 82f, 167f)
                quadTo(82f, 155f, 91f, 146f)
                quadTo(100f, 137f, 112f, 137f)
                quadTo(124f, 137f, 133f, 146f)
                lineTo(815f, 828f)
                quadTo(824f, 837f, 823.5f, 849f)
                quadTo(823f, 861f, 814f, 870f)
                quadTo(805f, 879f, 793f, 879f)
                quadTo(781f, 879f, 772f, 870f)
                close()
                moveTo(392f, 495f)
                close()
                moveTo(392f, 648f)
                lineTo(485f, 589f)
                lineTo(392f, 495f)
                lineTo(392f, 648f)
                close()
                moveTo(661f, 477f)
                close()
            }
        }.build()
        return _PlayDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PlayDisabled: ImageVector? = null
