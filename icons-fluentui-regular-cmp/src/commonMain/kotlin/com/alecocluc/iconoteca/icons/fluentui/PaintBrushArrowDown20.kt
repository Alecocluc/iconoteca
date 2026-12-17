package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrushArrowDown20: ImageVector
    get() {
        if (_PaintBrushArrowDown20 != null) {
            return _PaintBrushArrowDown20!!
        }
        _PaintBrushArrowDown20 = ImageVector.Builder(
            name = "PaintBrushArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(6f, 5f)
                verticalLineToRelative(1.47f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, 0f, 0.06f)
                verticalLineToRelative(1.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                verticalLineToRelative(0.5f)
                arcTo(13.57f, 13.57f, 0f, false, true, 4.8f, 17f)
                horizontalLineToRelative(1.37f)
                lineToRelative(0.02f, -0.04f)
                arcToRelative(16.46f, 16.46f, 0f, false, false, 0.66f, -1.7f)
                arcTo(3f, 3f, 0f, false, false, 7f, 14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.32f, -0.08f, 0.69f, -0.18f, 1.03f)
                arcTo(10.96f, 10.96f, 0f, false, true, 7.28f, 17f)
                horizontalLineToRelative(1.24f)
                lineToRelative(0.18f, -0.42f)
                curveToRelative(0.17f, -0.4f, 0.3f, -0.83f, 0.3f, -1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.47f, -0.2f, 1.05f, -0.37f, 1.46f)
                lineTo(9.6f, 17f)
                horizontalLineToRelative(1.48f)
                curveToRelative(0.07f, 0.2f, 0.19f, 0.4f, 0.35f, 0.56f)
                lineToRelative(0.44f, 0.44f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.76f)
                lineToRelative(0.01f, -0.02f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, 0.2f, -0.38f)
                arcTo(12.57f, 12.57f, 0f, false, false, 5f, 11.5f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(0f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(15f, 17.29f)
                verticalLineTo(13.5f)
                close()
            }
        }.build()
        return _PaintBrushArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrushArrowDown20: ImageVector? = null
