package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SignalCellularOff: ImageVector
    get() {
        if (_SignalCellularOff != null) {
            return _SignalCellularOff!!
        }
        _SignalCellularOff = ImageVector.Builder(
            name = "SignalCellularOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 820f)
                lineTo(734f, 820f)
                lineTo(479f, 565f)
                lineTo(224f, 820f)
                close()
                moveTo(845f, 931f)
                lineTo(794f, 880f)
                lineTo(80f, 880f)
                lineTo(437f, 523f)
                lineTo(109f, 195f)
                lineTo(152f, 152f)
                lineTo(888f, 888f)
                lineTo(845f, 931f)
                close()
                moveTo(880f, 794f)
                lineTo(820f, 734f)
                lineTo(820f, 224f)
                lineTo(565f, 479f)
                lineTo(523f, 437f)
                lineTo(880f, 80f)
                lineTo(880f, 794f)
                close()
                moveTo(693f, 606f)
                close()
                moveTo(607f, 692f)
                close()
            }
        }.build()
        return _SignalCellularOff!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularOff: ImageVector? = null
