package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TwitchLogo: ImageVector
    get() {
        if (_TwitchLogo != null) {
            return _TwitchLogo!!
        }
        _TwitchLogo = ImageVector.Builder(
            name = "TwitchLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(60f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 19.68f, 9.22f)
                lineTo(124.34f, 212f)
                horizontalLineTo(165.1f)
                arcToRelative(20.06f, 20.06f, 0f, false, false, 12.81f, -4.64f)
                lineToRelative(42.89f, -35.74f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, 7.2f, -15.37f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 126.38f)
                lineTo(163.66f, 188f)
                horizontalLineTo(122.9f)
                arcToRelative(20.06f, 20.06f, 0f, false, false, -12.81f, 4.64f)
                lineTo(84f, 214.38f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(156f, 136f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _TwitchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitchLogo: ImageVector? = null
