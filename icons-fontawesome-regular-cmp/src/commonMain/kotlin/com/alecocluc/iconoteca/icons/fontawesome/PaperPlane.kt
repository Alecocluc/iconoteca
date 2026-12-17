package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.PaperPlane: ImageVector
    get() {
        if (_PaperPlane != null) {
            return _PaperPlane!!
        }
        _PaperPlane = ImageVector.Builder(
            name = "PaperPlane",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290.5f, 287.7f)
                lineTo(491.4f, 86.9f)
                lineTo(359f, 456.3f)
                lineTo(290.5f, 287.7f)
                close()
                moveTo(457.4f, 53f)
                lineTo(256.6f, 253.8f)
                lineTo(88f, 185.3f)
                lineTo(457.4f, 53f)
                close()
                moveTo(38.1f, 216.8f)
                lineToRelative(205.8f, 83.6f)
                lineToRelative(83.6f, 205.8f)
                curveToRelative(5.3f, 13.1f, 18.1f, 21.7f, 32.3f, 21.7f)
                curveToRelative(14.7f, 0f, 27.8f, -9.2f, 32.8f, -23.1f)
                lineTo(570.6f, 8f)
                curveToRelative(3.5f, -9.8f, 1f, -20.6f, -6.3f, -28f)
                reflectiveCurveToRelative(-18.2f, -9.8f, -28f, -6.3f)
                lineTo(39.4f, 151.7f)
                curveToRelative(-13.9f, 5f, -23.1f, 18.1f, -23.1f, 32.8f)
                curveToRelative(0f, 14.2f, 8.6f, 27f, 21.7f, 32.3f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null
