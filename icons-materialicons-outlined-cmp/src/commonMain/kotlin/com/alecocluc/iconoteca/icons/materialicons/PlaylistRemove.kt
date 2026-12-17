package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PlaylistRemove: ImageVector
    get() {
        if (_PlaylistRemove != null) {
            return _PlaylistRemove!!
        }
        _PlaylistRemove = ImageVector.Builder(
            name = "PlaylistRemove",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 10f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(11f)
                verticalLineTo(6f)
                close()
                moveTo(3f, 16f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(11.41f, 6f)
                lineTo(17f, 19.41f)
                lineTo(19.59f, 22f)
                lineTo(21f, 20.59f)
                lineTo(18.41f, 18f)
                lineTo(21f, 15.41f)
                lineTo(19.59f, 14f)
                lineTo(17f, 16.59f)
                lineTo(14.41f, 14f)
                lineTo(13f, 15.41f)
                lineTo(15.59f, 18f)
                lineTo(13f, 20.59f)
                lineTo(14.41f, 22f)
                close()
            }
        }.build()
        return _PlaylistRemove!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistRemove: ImageVector? = null
