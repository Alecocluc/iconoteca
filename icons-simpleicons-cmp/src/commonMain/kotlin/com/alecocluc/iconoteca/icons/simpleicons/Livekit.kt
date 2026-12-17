package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Livekit: ImageVector
    get() {
        if (_Livekit != null) {
            return _Livekit!!
        }
        _Livekit = ImageVector.Builder(
            name = "Livekit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(14.4f)
                verticalLineToRelative(-4.799f)
                horizontalLineToRelative(4.8f)
                verticalLineTo(24f)
                horizontalLineTo(24f)
                verticalLineToRelative(-4.8f)
                horizontalLineToRelative(-4.799f)
                verticalLineToRelative(-4.8f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(4.8f)
                horizontalLineTo(4.8f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(14.4f, 14.4f)
                verticalLineTo(9.602f)
                horizontalLineToRelative(4.801f)
                verticalLineTo(4.8f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(4.8f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(4.8f)
                horizontalLineTo(9.6f)
                verticalLineToRelative(4.8f)
                horizontalLineToRelative(4.8f)
                close()
            }
        }.build()
        return _Livekit!!
    }

@Suppress("ObjectPropertyName")
private var _Livekit: ImageVector? = null
