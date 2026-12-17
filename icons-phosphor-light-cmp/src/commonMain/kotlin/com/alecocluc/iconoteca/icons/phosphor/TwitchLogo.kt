package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TwitchLogo: ImageVector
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
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(66f)
                verticalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 9.84f, 4.61f)
                lineToRelative(45.78f, -38.15f)
                arcToRelative(2f, 2f, 0f, false, true, 1.28f, -0.46f)
                horizontalLineToRelative(42.2f)
                arcToRelative(14f, 14f, 0f, false, false, 9f, -3.25f)
                lineTo(217f, 167f)
                arcToRelative(14f, 14f, 0f, false, false, 5f, -10.76f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 122.25f)
                arcToRelative(2f, 2f, 0f, false, true, -0.72f, 1.54f)
                lineToRelative(-42.9f, 35.75f)
                arcToRelative(2f, 2f, 0f, false, true, -1.28f, 0.46f)
                horizontalLineTo(122.9f)
                arcToRelative(14f, 14f, 0f, false, false, -9f, 3.25f)
                lineTo(78f, 227.19f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(174f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _TwitchLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TwitchLogo: ImageVector? = null
