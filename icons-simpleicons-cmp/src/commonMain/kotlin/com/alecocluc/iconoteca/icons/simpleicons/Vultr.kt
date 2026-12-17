package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vultr: ImageVector
    get() {
        if (_Vultr != null) {
            return _Vultr!!
        }
        _Vultr = ImageVector.Builder(
            name = "Vultr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.36f, 2.172f)
                arcTo(1.194f, 1.194f, 0f, false, false, 7.348f, 1.6f)
                horizontalLineTo(1.2f)
                arcTo(1.2f, 1.2f, 0f, false, false, 0f, 2.8f)
                arcToRelative(1.211f, 1.211f, 0f, false, false, 0.182f, 0.64f)
                lineToRelative(11.6f, 18.4f)
                arcToRelative(1.206f, 1.206f, 0f, false, false, 2.035f, 0f)
                lineToRelative(3.075f, -4.874f)
                arcToRelative(1.229f, 1.229f, 0f, false, false, 0.182f, -0.64f)
                arcToRelative(1.211f, 1.211f, 0f, false, false, -0.182f, -0.642f)
                close()
                moveToRelative(10.349f, 8.68f)
                arcToRelative(1.206f, 1.206f, 0f, false, false, 2.035f, 0f)
                lineTo(21.8f, 9.178f)
                lineToRelative(2.017f, -3.2f)
                arcToRelative(1.211f, 1.211f, 0f, false, false, 0.183f, -0.64f)
                arcToRelative(1.229f, 1.229f, 0f, false, false, -0.183f, -0.64f)
                lineToRelative(-1.6f, -2.526f)
                arcToRelative(1.206f, 1.206f, 0f, false, false, -1.016f, -0.571f)
                horizontalLineToRelative(-6.148f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, -1.201f, 1.2f)
                arcToRelative(1.143f, 1.143f, 0f, false, false, 0.188f, 0.64f)
                close()
            }
        }.build()
        return _Vultr!!
    }

@Suppress("ObjectPropertyName")
private var _Vultr: ImageVector? = null
