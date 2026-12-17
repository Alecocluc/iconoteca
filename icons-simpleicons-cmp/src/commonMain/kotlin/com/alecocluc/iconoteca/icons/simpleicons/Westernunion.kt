package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Westernunion: ImageVector
    get() {
        if (_Westernunion != null) {
            return _Westernunion!!
        }
        _Westernunion = ImageVector.Builder(
            name = "Westernunion",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.799f, 5.188f)
                horizontalLineToRelative(5.916f)
                lineTo(24f, 9.155f)
                lineToRelative(-4.643f, 8.043f)
                curveToRelative(-1.246f, 2.153f, -3.28f, 2.153f, -4.526f, 0f)
                lineTo(7.893f, 5.188f)
                horizontalLineToRelative(5.919f)
                lineToRelative(4.273f, 7.39f)
                arcToRelative(1.127f, 1.127f, 0f, false, false, 1.981f, 0.002f)
                lineToRelative(-4.267f, -7.392f)
                close()
                moveTo(0f, 5.188f)
                horizontalLineToRelative(5.921f)
                lineToRelative(6.237f, 10.802f)
                lineToRelative(-0.697f, 1.204f)
                curveToRelative(-1.246f, 2.153f, -3.285f, 2.153f, -4.531f, 0f)
                lineTo(0f, 5.188f)
                close()
            }
        }.build()
        return _Westernunion!!
    }

@Suppress("ObjectPropertyName")
private var _Westernunion: ImageVector? = null
