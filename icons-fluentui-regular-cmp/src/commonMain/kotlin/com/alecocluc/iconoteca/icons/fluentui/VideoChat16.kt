package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoChat16: ImageVector
    get() {
        if (_VideoChat16 != null) {
            return _VideoChat16!!
        }
        _VideoChat16 = ImageVector.Builder(
            name = "VideoChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(0.1f)
                curveToRelative(0.33f, -0.17f, 0.67f, -0.3f, 1.03f, -0.4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.2f, 1.47f)
                curveToRelative(-0.1f, 0.36f, -0.23f, 0.7f, -0.4f, 1.03f)
                horizontalLineToRelative(0.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-0.13f)
                lineToRelative(2.04f, 1.4f)
                curveToRelative(0.82f, 0.58f, 1.96f, -0.01f, 1.96f, -1.02f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1f, -1.14f, -1.6f, -1.96f, -1.03f)
                lineTo(12f, 5.62f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 3f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(12f, 6.84f)
                lineToRelative(2.6f, -1.8f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(12f, 9.16f)
                verticalLineToRelative(-2.3f)
                close()
                moveTo(4.5f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3.94f, -2.32f)
                lineToRelative(-0.54f, 1.8f)
                curveToRelative(-0.1f, 0.3f, 0.2f, 0.6f, 0.5f, 0.5f)
                lineToRelative(1.8f, -0.54f)
                curveToRelative(0.64f, 0.36f, 1.39f, 0.56f, 2.18f, 0.56f)
                close()
                moveTo(2f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _VideoChat16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat16: ImageVector? = null
