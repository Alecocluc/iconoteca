package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ServerSurface16: ImageVector
    get() {
        if (_ServerSurface16 != null) {
            return _ServerSurface16!!
        }
        _ServerSurface16 = ImageVector.Builder(
            name = "ServerSurface16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 13f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.5f, 1f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4f, 2.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(0.65f, -8.85f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                close()
                moveToRelative(0f, 4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                close()
                moveToRelative(0f, 2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6.5f, 10f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, -0.85f)
                close()
                moveToRelative(7.82f, 4.17f)
                lineToRelative(-1.5f, -4f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12f, 10f)
                verticalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 11.5f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.32f)
                lineToRelative(-1.5f, 4f)
                curveToRelative(-0.03f, 0.08f, -0.04f, 0.16f, -0.03f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.44f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.41f, -0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, -0.46f)
                close()
            }
        }.build()
        return _ServerSurface16!!
    }

@Suppress("ObjectPropertyName")
private var _ServerSurface16: ImageVector? = null
