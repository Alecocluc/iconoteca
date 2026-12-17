package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonOff24: ImageVector
    get() {
        if (_VideoPersonOff24 != null) {
            return _VideoPersonOff24!!
        }
        _VideoPersonOff24 = ImageVector.Builder(
            name = "VideoPersonOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(18.94f, 20f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.86f, 0.49f, -1.61f, 1.2f, -1.99f)
                lineToRelative(-0.98f, -0.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(13.27f, 14.34f)
                lineToRelative(-1.05f, -1.06f)
                horizontalLineTo(8.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.24f, 0.2f)
                lineToRelative(-0.01f, 0.05f)
                verticalLineToRelative(2.75f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-1.94f)
                close()
                moveTo(11.94f, 13f)
                arcTo(3f, 3f, 0f, false, true, 9f, 10.06f)
                lineTo(4.44f, 5.5f)
                horizontalLineToRelative(-0.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(7f)
                verticalLineToRelative(-2.75f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.74f)
                lineToRelative(0.15f, -0.01f)
                horizontalLineToRelative(4.19f)
                lineToRelative(-1f, -1f)
                close()
                moveToRelative(-0.23f, -4.47f)
                lineToRelative(-1.16f, -1.16f)
                arcToRelative(3f, 3f, 0f, false, true, 4.08f, 4.08f)
                lineToRelative(-1.16f, -1.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.76f, -1.76f)
                close()
                moveToRelative(8.79f, 8.78f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(8.68f)
                lineTo(7.18f, 4f)
                horizontalLineToRelative(12.57f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.32f, -0.07f, 0.61f, -0.18f, 0.89f)
                lineTo(20.5f, 17.3f)
                close()
            }
        }.build()
        return _VideoPersonOff24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonOff24: ImageVector? = null
