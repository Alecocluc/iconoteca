package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SubdirectoryArrowLeft: ImageVector
    get() {
        if (_SubdirectoryArrowLeft != null) {
            return _SubdirectoryArrowLeft!!
        }
        _SubdirectoryArrowLeft = ImageVector.Builder(
            name = "SubdirectoryArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(394f, 840f)
                lineTo(160f, 603f)
                lineTo(393f, 370f)
                lineTo(436f, 413f)
                lineTo(274f, 575f)
                lineTo(700f, 575f)
                lineTo(700f, 160f)
                lineTo(760f, 160f)
                lineTo(760f, 635f)
                lineTo(275f, 635f)
                lineTo(437f, 797f)
                lineTo(394f, 840f)
                close()
            }
        }.build()
        return _SubdirectoryArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SubdirectoryArrowLeft: ImageVector? = null
