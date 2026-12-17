package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBucket16: ImageVector
    get() {
        if (_PaintBucket16 != null) {
            return _PaintBucket16!!
        }
        _PaintBucket16 = ImageVector.Builder(
            name = "PaintBucket16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.93f)
                curveToRelative(0.16f, 0.07f, 0.3f, 0.17f, 0.43f, 0.3f)
                lineToRelative(3.72f, 3.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.13f)
                lineToRelative(-5.07f, 5.07f)
                curveToRelative(-0.6f, 0.6f, -1.57f, 0.58f, -2.15f, -0.03f)
                lineTo(1.31f, 9.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.03f, -2.1f)
                lineTo(6.3f, 2.74f)
                curveToRelative(0.2f, -0.2f, 0.44f, -0.33f, 0.69f, -0.4f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(7f, 4.5f)
                verticalLineTo(3.46f)
                lineTo(2.46f, 8f)
                horizontalLineToRelative(8.83f)
                lineToRelative(0.15f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(8f, 3.7f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(1.95f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, 0.11f)
                lineToRelative(3.62f, 3.8f)
                curveToRelative(0.19f, 0.2f, 0.51f, 0.21f, 0.71f, 0.01f)
                lineTo(10.3f, 9f)
                horizontalLineTo(1.95f)
                close()
                moveToRelative(10.97f, 1.22f)
                arcToRelative(0.56f, 0.56f, 0f, false, false, -0.84f, 0f)
                lineToRelative(-1.15f, 1.32f)
                arcToRelative(2.09f, 2.09f, 0f, true, false, 3.14f, 0f)
                lineToRelative(-1.15f, -1.32f)
                close()
                moveToRelative(-1.24f, 1.98f)
                lineToRelative(0.82f, -0.94f)
                lineToRelative(0.82f, 0.94f)
                arcToRelative(1.09f, 1.09f, 0f, true, true, -1.64f, 0f)
                close()
            }
        }.build()
        return _PaintBucket16!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket16: ImageVector? = null
