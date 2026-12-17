package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TiktokLogo: ImageVector
    get() {
        if (_TiktokLogo != null) {
            return _TiktokLogo!!
        }
        _TiktokLogo = ImageVector.Builder(
            name = "TiktokLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 68f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, -44f, -44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(156f)
                arcToRelative(16f, 16f, 0f, true, true, -22.85f, -14.47f)
                arcTo(12f, 12f, 0f, false, false, 100f, 130.69f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 85.9f, 76.19f)
                arcToRelative(79.35f, 79.35f, 0f, false, false, -47.08f, 27.74f)
                arcTo(81.84f, 81.84f, 0f, false, false, 20f, 156f)
                arcToRelative(80f, 80f, 0f, false, false, 160f, 0f)
                verticalLineTo(122.67f)
                arcTo(107.47f, 107.47f, 0f, false, false, 224f, 132f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 224f, 68f)
                close()
                moveToRelative(-12f, 39.15f)
                arcToRelative(83.05f, 83.05f, 0f, false, true, -37f, -14.91f)
                arcTo(12f, 12f, 0f, false, false, 156f, 102f)
                verticalLineToRelative(54f)
                arcToRelative(56f, 56f, 0f, false, true, -112f, 0f)
                arcToRelative(57.86f, 57.86f, 0f, false, true, 32f, -51.56f)
                verticalLineTo(124f)
                arcToRelative(40f, 40f, 0f, true, false, 64f, 32f)
                verticalLineTo(36f)
                horizontalLineToRelative(17.06f)
                arcTo(68.21f, 68.21f, 0f, false, false, 212f, 90.94f)
                close()
            }
        }.build()
        return _TiktokLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TiktokLogo: ImageVector? = null
