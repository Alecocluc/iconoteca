package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Remote: ImageVector
    get() {
        if (_Remote != null) {
            return _Remote!!
        }
        _Remote = ImageVector.Builder(
            name = "Remote",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.14573f, 5.14704f)
                curveTo(3.34064f, 4.95221f, 3.65776f, 4.95237f, 3.85277f, 5.14704f)
                lineTo(7.85277f, 9.14704f)
                lineTo(7.85374f, 9.14606f)
                curveTo(8.04873f, 9.34105f, 8.0487f, 9.65809f, 7.85374f, 9.8531f)
                lineTo(3.85374f, 13.8531f)
                curveTo(3.7558f, 13.951f, 3.62815f, 13.9995f, 3.50023f, 13.9996f)
                curveTo(3.37223f, 13.9996f, 3.24373f, 13.9501f, 3.14573f, 13.8531f)
                curveTo(2.95103f, 13.6581f, 2.95083f, 13.341f, 3.14573f, 13.1461f)
                lineTo(6.79222f, 9.50056f)
                lineTo(3.14573f, 5.85407f)
                curveTo(2.95104f, 5.65905f, 2.95084f, 5.34194f, 3.14573f, 5.14704f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.1457f, 1.14704f)
                curveTo(12.3406f, 0.952206f, 12.6578f, 0.952371f, 12.8528f, 1.14704f)
                curveTo(13.0477f, 1.34202f, 13.0477f, 1.65907f, 12.8528f, 1.85407f)
                lineTo(9.20726f, 5.50056f)
                lineTo(12.8537f, 9.14704f)
                curveTo(13.0487f, 9.34202f, 13.0487f, 9.65907f, 12.8537f, 9.85407f)
                curveTo(12.7558f, 9.95101f, 12.6282f, 10.0005f, 12.5002f, 10.0006f)
                curveTo(12.3722f, 10.0006f, 12.2437f, 9.95207f, 12.1457f, 9.85407f)
                lineTo(8.14573f, 5.85407f)
                curveTo(7.95104f, 5.65905f, 7.95084f, 5.34194f, 8.14573f, 5.14704f)
                lineTo(12.1457f, 1.14704f)
                close()
            }
        }.build()
        return _Remote!!
    }

@Suppress("ObjectPropertyName")
private var _Remote: ImageVector? = null
