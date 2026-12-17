package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.VideoChat: ImageVector
    get() {
        if (_VideoChat != null) {
            return _VideoChat!!
        }
        _VideoChat = ImageVector.Builder(
            name = "VideoChat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2f)
                verticalLineToRelative(20f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(15f, 11f)
                lineToRelative(-2f, -1.99f)
                verticalLineTo(14f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2.99f)
                lineTo(17f, 7f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _VideoChat!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat: ImageVector? = null
