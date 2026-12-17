package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TwitchLogo: ImageVector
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
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(68f)
                verticalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 2.3f, 3.62f)
                arcTo(3.9f, 3.9f, 0f, false, false, 72f, 244f)
                arcToRelative(4f, 4f, 0f, false, false, 2.56f, -0.93f)
                lineToRelative(45.78f, -38.14f)
                arcToRelative(4f, 4f, 0f, false, true, 2.56f, -0.93f)
                horizontalLineToRelative(42.2f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, 7.69f, -2.78f)
                lineToRelative(42.89f, -35.75f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 4.32f, -9.22f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 120.25f)
                arcToRelative(4f, 4f, 0f, false, true, -1.44f, 3.08f)
                lineToRelative(-42.9f, 35.74f)
                arcToRelative(4f, 4f, 0f, false, true, -2.56f, 0.93f)
                horizontalLineTo(122.9f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -7.69f, 2.78f)
                lineTo(76f, 231.46f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(172f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _TwitchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitchLogo: ImageVector? = null
