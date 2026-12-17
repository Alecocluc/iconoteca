package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Elixir: ImageVector
    get() {
        if (_Elixir != null) {
            return _Elixir!!
        }
        _Elixir = ImageVector.Builder(
            name = "Elixir",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.793f, 16.575f)
                curveToRelative(0f, 3.752f, -2.927f, 7.426f, -7.743f, 7.426f)
                curveToRelative(-5.249f, 0f, -7.843f, -3.71f, -7.843f, -8.29f)
                curveToRelative(0f, -5.21f, 3.892f, -12.952f, 8f, -15.647f)
                arcToRelative(0.397f, 0.397f, 0f, false, true, 0.61f, 0.371f)
                arcToRelative(9.716f, 9.716f, 0f, false, false, 1.694f, 6.518f)
                curveToRelative(0.522f, 0.795f, 1.092f, 1.478f, 1.763f, 2.352f)
                curveToRelative(0.94f, 1.227f, 1.637f, 1.906f, 2.644f, 3.842f)
                lineToRelative(0.015f, 0.028f)
                arcToRelative(7.107f, 7.107f, 0f, false, true, 0.86f, 3.4f)
                close()
            }
        }.build()
        return _Elixir!!
    }

@Suppress("ObjectPropertyName")
private var _Elixir: ImageVector? = null
