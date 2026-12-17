package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wazirx: ImageVector
    get() {
        if (_Wazirx != null) {
            return _Wazirx!!
        }
        _Wazirx = ImageVector.Builder(
            name = "Wazirx",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.965f, 21.964f)
                horizontalLineToRelative(21.924f)
                verticalLineToRelative(-2.485f)
                horizontalLineTo(0.965f)
                verticalLineToRelative(2.485f)
                close()
                moveToRelative(6.752f, -3.81f)
                horizontalLineToRelative(15.195f)
                lineTo(24f, 6.343f)
                lineTo(7.717f, 18.155f)
                close()
                moveToRelative(9.384f, -8.704f)
                lineTo(5.205f, 18.072f)
                horizontalLineTo(1.93f)
                lineToRelative(6.045f, -9.814f)
                lineToRelative(3.858f, -6.22f)
                lineToRelative(5.269f, 7.412f)
                close()
                moveToRelative(-11.693f, 0.223f)
                lineTo(0f, 6.067f)
                lineToRelative(0.994f, 10.762f)
                lineToRelative(4.414f, -7.156f)
                close()
            }
        }.build()
        return _Wazirx!!
    }

@Suppress("ObjectPropertyName")
private var _Wazirx: ImageVector? = null
