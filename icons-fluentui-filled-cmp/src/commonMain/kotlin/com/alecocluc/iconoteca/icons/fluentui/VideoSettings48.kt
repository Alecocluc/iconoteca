package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoSettings48: ImageVector
    get() {
        if (_VideoSettings48 != null) {
            return _VideoSettings48!!
        }
        _VideoSettings48 = ImageVector.Builder(
            name = "VideoSettings48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14.25f)
                curveTo(4f, 10.8f, 6.8f, 8f, 10.25f, 8f)
                horizontalLineToRelative(14.5f)
                curveTo(28.2f, 8f, 31f, 10.8f, 31f, 14.25f)
                verticalLineToRelative(15.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -5.03f, 6.13f)
                arcTo(13f, 13f, 0f, false, false, 4f, 25.62f)
                verticalLineTo(14.25f)
                close()
                moveToRelative(34.9f, 19.17f)
                lineTo(33f, 29.34f)
                verticalLineTo(14.66f)
                lineToRelative(5.9f, -4.08f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.1f, 2.68f)
                verticalLineToRelative(17.48f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -5.1f, 2.68f)
                close()
                moveToRelative(-32f, -3.64f)
                lineToRelative(-0.99f, -3.2f)
                arcToRelative(11f, 11f, 0f, false, true, 3.1f, -1.83f)
                lineToRelative(2.48f, 2.56f)
                arcToRelative(2f, 2f, 0f, false, false, 2.88f, 0f)
                lineToRelative(2.52f, -2.6f)
                curveToRelative(1.12f, 0.42f, 2.16f, 1.03f, 3.08f, 1.78f)
                lineToRelative(-1f, 3.48f)
                arcToRelative(2f, 2f, 0f, false, false, 1.44f, 2.5f)
                lineToRelative(3.46f, 0.86f)
                arcToRelative(11.08f, 11.08f, 0f, false, true, -0.04f, 3.6f)
                lineToRelative(-3.26f, 0.75f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, 2.54f)
                lineToRelative(0.98f, 3.2f)
                curveToRelative(-0.92f, 0.76f, -1.96f, 1.39f, -3.1f, 1.83f)
                lineToRelative(-2.48f, -2.56f)
                arcToRelative(2f, 2f, 0f, false, false, -2.88f, 0f)
                lineToRelative(-2.52f, 2.6f)
                arcToRelative(10.99f, 10.99f, 0f, false, true, -3.08f, -1.78f)
                lineToRelative(1f, -3.48f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, -2.5f)
                lineToRelative(-3.46f, -0.86f)
                arcToRelative(11.09f, 11.09f, 0f, false, true, 0.04f, -3.6f)
                lineToRelative(3.26f, -0.75f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, -2.54f)
                close()
                moveTo(13f, 38f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
        }.build()
        return _VideoSettings48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSettings48: ImageVector? = null
