package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Infomaniak: ImageVector
    get() {
        if (_Infomaniak != null) {
            return _Infomaniak!!
        }
        _Infomaniak = ImageVector.Builder(
            name = "Infomaniak",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.4f, 0f)
                arcTo(2.395f, 2.395f, 0f, false, false, 0f, 2.4f)
                verticalLineToRelative(19.2f)
                curveTo(0f, 22.9296f, 1.0704f, 24f, 2.4f, 24f)
                horizontalLineToRelative(19.2f)
                curveToRelative(1.3296f, 0f, 2.4f, -1.0704f, 2.4f, -2.4f)
                verticalLineTo(2.4f)
                curveTo(24f, 1.0704f, 22.9296f, 0f, 21.6f, 0f)
                horizontalLineTo(10.112f)
                verticalLineToRelative(11.7119f)
                lineToRelative(3.648f, -4.128f)
                horizontalLineToRelative(6f)
                lineToRelative(-4.58f, 4.3506f)
                lineToRelative(4.868f, 8.1296f)
                horizontalLineToRelative(-5.52f)
                lineToRelative(-2.5938f, -5.0211f)
                lineTo(10.112f, 16.8f)
                verticalLineToRelative(3.264f)
                horizontalLineTo(5.12f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Infomaniak!!
    }

@Suppress("ObjectPropertyName")
private var _Infomaniak: ImageVector? = null
