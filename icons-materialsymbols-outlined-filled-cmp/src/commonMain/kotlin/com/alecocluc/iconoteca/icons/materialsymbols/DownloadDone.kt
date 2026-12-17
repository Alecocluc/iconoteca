package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DownloadDone: ImageVector
    get() {
        if (_DownloadDone != null) {
            return _DownloadDone!!
        }
        _DownloadDone = ImageVector.Builder(
            name = "DownloadDone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 623f)
                lineTo(160f, 403f)
                lineTo(203f, 361f)
                lineTo(380f, 538f)
                lineTo(758f, 160f)
                lineTo(800f, 203f)
                lineTo(380f, 623f)
                close()
                moveTo(200f, 800f)
                lineTo(200f, 740f)
                lineTo(760f, 740f)
                lineTo(760f, 800f)
                lineTo(200f, 800f)
                close()
            }
        }.build()
        return _DownloadDone!!
    }

@Suppress("ObjectPropertyName")
private var _DownloadDone: ImageVector? = null
