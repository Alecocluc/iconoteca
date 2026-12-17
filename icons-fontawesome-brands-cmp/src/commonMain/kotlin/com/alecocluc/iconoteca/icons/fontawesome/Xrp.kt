package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Xrp: ImageVector
    get() {
        if (_Xrp != null) {
            return _Xrp!!
        }
        _Xrp = ImageVector.Builder(
            name = "Xrp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(157.1f, 313.5f)
                curveToRelative(54.7f, -54.1f, 143.4f, -54.2f, 198.2f, 0f)
                lineToRelative(152.1f, 150.5f)
                lineToRelative(-72.7f, 0f)
                lineToRelative(-115.8f, -114.6f)
                curveToRelative(-34.7f, -34.3f, -90.8f, -34.3f, -125.5f, 0f)
                lineTo(77.7f, 464f)
                lineTo(5f, 464f)
                lineTo(157.1f, 313.5f)
                close()
                moveToRelative(36.3f, -151.8f)
                curveToRelative(34.7f, 34.3f, 90.8f, 34.3f, 125.5f, 0f)
                lineTo(433.8f, 48f)
                lineTo(506.4f, 48f)
                lineTo(355.2f, 197.6f)
                curveToRelative(-54.7f, 54.1f, -143.4f, 54.1f, -198.1f, 0f)
                lineTo(5.9f, 48f)
                lineTo(78.6f, 48f)
                lineTo(193.4f, 161.7f)
                close()
            }
        }.build()
        return _Xrp!!
    }

@Suppress("ObjectPropertyName")
private var _Xrp: ImageVector? = null
