package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FileDownloadOff: ImageVector
    get() {
        if (_FileDownloadOff != null) {
            return _FileDownloadOff!!
        }
        _FileDownloadOff = ImageVector.Builder(
            name = "FileDownloadOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(714f, 800f)
                lineTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 597f)
                lineTo(220f, 597f)
                lineTo(220f, 740f)
                lineTo(654f, 740f)
                lineTo(520f, 606f)
                lineTo(480f, 647f)
                lineTo(287f, 454f)
                lineTo(328f, 414f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(606f, 521f)
                lineTo(563f, 477f)
                lineTo(630f, 411f)
                lineTo(673f, 454f)
                lineTo(606f, 521f)
                close()
                moveTo(510f, 424f)
                lineTo(450f, 364f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 424f)
                close()
                moveTo(800f, 718f)
                lineTo(740f, 658f)
                lineTo(740f, 597f)
                lineTo(800f, 597f)
                lineTo(800f, 718f)
                close()
            }
        }.build()
        return _FileDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileDownloadOff: ImageVector? = null
