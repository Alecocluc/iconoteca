package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBrushArrowDown20: ImageVector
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
                moveTo(3.57f, 17.24f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4f, 18f)
                horizontalLineToRelative(1.7f)
                lineToRelative(0.02f, -0.03f)
                curveToRelative(0.26f, -0.54f, 0.55f, -1.14f, 0.79f, -1.71f)
                curveToRelative(0.3f, -0.73f, 0.49f, -1.35f, 0.49f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.63f, -0.27f, 1.41f, -0.57f, 2.14f)
                curveToRelative(-0.19f, 0.46f, -0.4f, 0.92f, -0.61f, 1.36f)
                horizontalLineTo(8f)
                curveToRelative(0.2f, -0.39f, 0.43f, -0.8f, 0.61f, -1.21f)
                curveToRelative(0.24f, -0.54f, 0.39f, -0.99f, 0.39f, -1.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.53f, -0.23f, 1.15f, -0.48f, 1.7f)
                curveToRelative(-0.12f, 0.27f, -0.25f, 0.54f, -0.39f, 0.8f)
                horizontalLineToRelative(2.75f)
                lineToRelative(-0.44f, -0.44f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13f, 15.1f)
                verticalLineTo(13.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, -1.41f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.5f)
                arcToRelative(12.57f, 12.57f, 0f, false, true, -1.42f, 5.72f)
                verticalLineToRelative(0.02f)
                close()
                moveTo(5f, 10f)
                horizontalLineToRelative(10f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(3f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(10f, 3.5f)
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
