package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraDome48: ImageVector
    get() {
        if (_CameraDome48 != null) {
            return _CameraDome48!!
        }
        _CameraDome48 = ImageVector.Builder(
            name = "CameraDome48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7.25f)
                curveTo(4f, 5.45f, 5.46f, 4f, 7.25f, 4f)
                horizontalLineToRelative(33.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 7.25f)
                close()
                moveTo(24f, 18.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(18f, -8f)
                horizontalLineTo(6f)
                verticalLineToRelative(13f)
                arcToRelative(18f, 18f, 0f, false, false, 36f, 0f)
                verticalLineTo(13f)
                close()
                moveTo(13f, 27f)
                arcToRelative(11f, 11f, 0f, true, true, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, -22f, 0f)
                close()
            }
        }.build()
        return _CameraDome48!!
    }

@Suppress("ObjectPropertyName")
private var _CameraDome48: ImageVector? = null
