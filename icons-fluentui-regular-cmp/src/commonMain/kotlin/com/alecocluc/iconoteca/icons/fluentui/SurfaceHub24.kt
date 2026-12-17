package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SurfaceHub24: ImageVector
    get() {
        if (_SurfaceHub24 != null) {
            return _SurfaceHub24!!
        }
        _SurfaceHub24 = ImageVector.Builder(
            name = "SurfaceHub24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 2f)
                curveToRelative(0.41f, 0f, 0.74f, 0.33f, 0.75f, 0.73f)
                verticalLineToRelative(0.1f)
                lineToRelative(-1f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, 0.66f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-0.73f)
                lineTo(19f, 21.12f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.45f, 0.26f)
                lineToRelative(-0.03f, -0.1f)
                lineTo(16.9f, 18f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(-0.6f, 3.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.16f)
                lineToRelative(0.02f, -0.1f)
                lineToRelative(0.56f, -3.12f)
                horizontalLineTo(8.1f)
                lineToRelative(-0.6f, 3.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.16f)
                lineToRelative(0.02f, -0.1f)
                lineTo(7.48f, 13f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.73f)
                verticalLineToRelative(-0.1f)
                lineToRelative(1f, -9.5f)
                curveToRelative(0.04f, -0.35f, 0.31f, -0.62f, 0.65f, -0.66f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(13.5f)
                close()
                moveToRelative(-5.77f, 11f)
                horizontalLineTo(9f)
                lineToRelative(-0.63f, 3.5f)
                horizontalLineToRelative(4.48f)
                lineToRelative(0.63f, -3.5f)
                close()
                moveTo(16f, 13f)
                horizontalLineToRelative(-1f)
                lineToRelative(-0.63f, 3.5f)
                horizontalLineToRelative(2.26f)
                lineTo(16f, 13f)
                close()
                moveToRelative(2.42f, -9.5f)
                horizontalLineToRelative(-12f)
                lineToRelative(-0.84f, 8f)
                horizontalLineToRelative(12f)
                lineToRelative(0.84f, -8f)
                close()
            }
        }.build()
        return _SurfaceHub24!!
    }

@Suppress("ObjectPropertyName")
private var _SurfaceHub24: ImageVector? = null
