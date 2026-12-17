package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Privatedivision: ImageVector
    get() {
        if (_Privatedivision != null) {
            return _Privatedivision!!
        }
        _Privatedivision = ImageVector.Builder(
            name = "Privatedivision",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.384f, 0.248f)
                arcTo(0.422f, 0.422f, 0f, false, false, 11.998f, 0f)
                arcToRelative(0.427f, 0.427f, 0f, false, false, -0.387f, 0.248f)
                lineTo(6.172f, 12.002f)
                lineToRelative(5.441f, 11.752f)
                arcToRelative(0.428f, 0.428f, 0f, false, false, 0.616f, 0.18f)
                arcToRelative(0.428f, 0.428f, 0f, false, false, 0.157f, -0.18f)
                lineToRelative(5.443f, -11.752f)
                lineTo(12.384f, 0.248f)
                close()
                moveToRelative(-0.386f, 18.449f)
                lineToRelative(-3.101f, -6.695f)
                lineToRelative(3.101f, -6.697f)
                lineToRelative(3.1f, 6.697f)
                lineToRelative(-3.1f, 6.695f)
                close()
            }
        }.build()
        return _Privatedivision!!
    }

@Suppress("ObjectPropertyName")
private var _Privatedivision: ImageVector? = null
