package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SwitchVideo: ImageVector
    get() {
        if (_SwitchVideo != null) {
            return _SwitchVideo!!
        }
        _SwitchVideo = ImageVector.Builder(
            name = "SwitchVideo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 9.5f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-4.5f)
                lineToRelative(4f, 4f)
                verticalLineToRelative(-13f)
                lineToRelative(-4f, 4f)
                close()
                moveToRelative(-5f, 6f)
                verticalLineTo(13f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                lineTo(3.5f, 12f)
                lineTo(7f, 8.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(6f)
                verticalLineTo(8.5f)
                lineToRelative(3.5f, 3.5f)
                lineToRelative(-3.5f, 3.5f)
                close()
            }
        }.build()
        return _SwitchVideo!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchVideo: ImageVector? = null
