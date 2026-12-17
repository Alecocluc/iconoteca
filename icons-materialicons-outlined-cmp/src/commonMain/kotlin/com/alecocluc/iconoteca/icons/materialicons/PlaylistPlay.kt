package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PlaylistPlay: ImageVector
    get() {
        if (_PlaylistPlay != null) {
            return _PlaylistPlay!!
        }
        _PlaylistPlay = ImageVector.Builder(
            name = "PlaylistPlay",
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
                moveToRelative(13f, -1f)
                verticalLineToRelative(8f)
                lineToRelative(6f, -4f)
                close()
            }
        }.build()
        return _PlaylistPlay!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistPlay: ImageVector? = null
