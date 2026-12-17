package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoChat48: ImageVector
    get() {
        if (_VideoChat48 != null) {
            return _VideoChat48!!
        }
        _VideoChat48 = ImageVector.Builder(
            name = "VideoChat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16.25f)
                curveTo(4f, 12.8f, 6.8f, 10f, 10.25f, 10f)
                horizontalLineToRelative(14.5f)
                curveTo(28.2f, 10f, 31f, 12.8f, 31f, 16.25f)
                verticalLineToRelative(15.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -6f, 6.24f)
                arcTo(13f, 13f, 0f, false, false, 4f, 23.62f)
                verticalLineToRelative(-7.37f)
                close()
                moveToRelative(34.9f, 19.17f)
                lineTo(33f, 31.34f)
                verticalLineTo(16.66f)
                lineToRelative(5.9f, -4.08f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.1f, 2.68f)
                verticalLineToRelative(17.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -5.1f, 2.68f)
                close()
                moveTo(13f, 22f)
                arcToRelative(11f, 11f, 0f, true, true, -5.26f, 20.66f)
                lineToRelative(-4.52f, 1.3f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -1.18f, -1.18f)
                lineToRelative(1.3f, -4.52f)
                arcTo(11f, 11f, 0f, false, true, 13f, 22f)
                close()
                moveToRelative(4f, 8f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveToRelative(-8f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _VideoChat48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat48: ImageVector? = null
