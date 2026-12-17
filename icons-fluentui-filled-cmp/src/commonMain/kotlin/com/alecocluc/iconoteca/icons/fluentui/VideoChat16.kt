package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoChat16: ImageVector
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
                moveTo(2f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.5f, 2.3f)
                arcTo(5.5f, 5.5f, 0f, false, false, 2f, 5.6f)
                verticalLineToRelative(-0.1f)
                close()
                moveToRelative(12.04f, 6.28f)
                lineTo(11.9f, 10.3f)
                lineToRelative(0.02f, -0.28f)
                verticalLineTo(5.98f)
                curveToRelative(0f, -0.1f, 0f, -0.19f, -0.02f, -0.28f)
                lineToRelative(2.14f, -1.48f)
                curveToRelative(0.82f, -0.57f, 1.96f, 0.02f, 1.96f, 1.03f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1f, -1.14f, 1.6f, -1.96f, 1.03f)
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
