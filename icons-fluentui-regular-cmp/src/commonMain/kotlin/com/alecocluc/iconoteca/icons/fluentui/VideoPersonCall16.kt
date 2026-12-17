package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonCall16: ImageVector
    get() {
        if (_VideoPersonCall16 != null) {
            return _VideoPersonCall16!!
        }
        _VideoPersonCall16 = ImageVector.Builder(
            name = "VideoPersonCall16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveTo(1f, 4.75f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.43f)
                arcTo(2.3f, 2.3f, 0f, false, false, 14f, 5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.96f, 0.71f)
                curveToRelative(-0.49f, -0.07f, -0.98f, 0.04f, -1.4f, 0.29f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.56f)
                curveToRelative(-0.26f, 0.3f, -0.43f, 0.64f, -0.51f, 1f)
                horizontalLineToRelative(-5.3f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(11.58f, 2.83f)
                lineToRelative(0.29f, -0.75f)
                arcToRelative(1.32f, 1.32f, 0f, false, true, 1.74f, -0.73f)
                lineToRelative(0.39f, 0.17f)
                curveToRelative(0.47f, 0.2f, 0.86f, 0.57f, 0.94f, 1.06f)
                curveToRelative(0.46f, 2.73f, -1.9f, 6.6f, -4.63f, 7.59f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -1.44f, -0.25f)
                lineToRelative(-0.35f, -0.23f)
                curveToRelative(-0.6f, -0.41f, -0.7f, -1.24f, -0.2f, -1.79f)
                lineToRelative(0.54f, -0.6f)
                curveToRelative(0.26f, -0.3f, 0.66f, -0.42f, 1.04f, -0.33f)
                lineToRelative(1.22f, 0.29f)
                curveToRelative(0.97f, -0.6f, 1.5f, -1.46f, 1.56f, -2.56f)
                lineToRelative(-0.88f, -0.86f)
                arcToRelative(0.94f, 0.94f, 0f, false, true, -0.22f, -1f)
                close()
            }
        }.build()
        return _VideoPersonCall16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonCall16: ImageVector? = null
