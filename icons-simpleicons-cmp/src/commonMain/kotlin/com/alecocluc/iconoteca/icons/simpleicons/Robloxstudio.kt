package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Robloxstudio: ImageVector
    get() {
        if (_Robloxstudio != null) {
            return _Robloxstudio!!
        }
        _Robloxstudio = ImageVector.Builder(
            name = "Robloxstudio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.936f, 15.356f)
                lineTo(1.826f, 12.112f)
                lineTo(0f, 18.93f)
                lineTo(18.928f, 24f)
                lineTo(21.608f, 14.01f)
                lineTo(14.79f, 12.18f)
                lineTo(13.936f, 15.356f)
                close()
                moveTo(5.072f, 0f)
                lineTo(2.394f, 9.992f)
                lineTo(9.21f, 11.822f)
                lineTo(10.064f, 8.644f)
                lineTo(22.174f, 11.89f)
                lineTo(24f, 5.072f)
                lineTo(5.072f, 0f)
                close()
            }
        }.build()
        return _Robloxstudio!!
    }

@Suppress("ObjectPropertyName")
private var _Robloxstudio: ImageVector? = null
