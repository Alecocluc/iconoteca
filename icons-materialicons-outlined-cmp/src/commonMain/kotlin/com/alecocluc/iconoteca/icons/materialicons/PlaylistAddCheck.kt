package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PlaylistAddCheck: ImageVector
    get() {
        if (_PlaylistAddCheck != null) {
            return _PlaylistAddCheck!!
        }
        _PlaylistAddCheck = ImageVector.Builder(
            name = "PlaylistAddCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(17.59f, -2.07f)
                lineToRelative(-4.25f, 4.24f)
                lineToRelative(-2.12f, -2.12f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(16.34f, 19f)
                lineTo(22f, 13.34f)
                close()
            }
        }.build()
        return _PlaylistAddCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistAddCheck: ImageVector? = null
