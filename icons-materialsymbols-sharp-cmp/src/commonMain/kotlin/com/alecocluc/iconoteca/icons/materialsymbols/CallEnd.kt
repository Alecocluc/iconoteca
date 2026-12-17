package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CallEnd: ImageVector
    get() {
        if (_CallEnd != null) {
            return _CallEnd!!
        }
        _CallEnd = ImageVector.Builder(
            name = "CallEnd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158f, 676f)
                lineTo(22f, 540f)
                lineTo(53f, 505f)
                quadTo(135f, 415f, 246.5f, 367.5f)
                quadTo(358f, 320f, 480f, 320f)
                quadTo(601f, 320f, 713f, 367.5f)
                quadTo(825f, 415f, 907f, 505f)
                lineTo(938f, 540f)
                lineTo(802f, 676f)
                lineTo(651f, 563f)
                lineTo(651f, 409f)
                quadTo(609f, 393f, 565.5f, 386.5f)
                quadTo(522f, 380f, 480f, 380f)
                quadTo(438f, 380f, 394.5f, 386.5f)
                quadTo(351f, 393f, 309f, 409f)
                lineTo(309f, 563f)
                lineTo(158f, 676f)
                close()
                moveTo(244f, 434f)
                quadTo(205f, 453f, 170.5f, 479.5f)
                quadTo(136f, 506f, 104f, 536f)
                lineTo(161f, 595f)
                lineTo(244f, 534f)
                lineTo(244f, 434f)
                close()
                moveTo(711f, 430f)
                lineTo(711f, 528f)
                lineTo(798f, 594f)
                lineTo(856f, 536f)
                quadTo(824f, 503f, 787.5f, 477.5f)
                quadTo(751f, 452f, 711f, 430f)
                close()
                moveTo(244f, 434f)
                close()
                moveTo(711f, 430f)
                close()
            }
        }.build()
        return _CallEnd!!
    }

@Suppress("ObjectPropertyName")
private var _CallEnd: ImageVector? = null
