package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeSubtract16: ImageVector
    get() {
        if (_ShapeSubtract16 != null) {
            return _ShapeSubtract16!!
        }
        _ShapeSubtract16 = ImageVector.Builder(
            name = "ShapeSubtract16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2.03f, 2.03f, 0f, false, false, 0.38f, 1.18f)
                arcTo(2f, 2f, 0f, false, false, 4f, 11f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1.14f, 1f)
                lineTo(3f, 5.14f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.14f)
                close()
                moveTo(3f, 6.56f)
                lineTo(6.56f, 3f)
                horizontalLineToRelative(1.58f)
                lineTo(3f, 8.14f)
                verticalLineTo(6.56f)
                close()
                moveTo(9.45f, 3.1f)
                arcTo(1f, 1f, 0f, false, true, 10f, 4f)
                verticalLineToRelative(0.3f)
                lineToRelative(-0.7f, 0.7f)
                horizontalLineTo(7.55f)
                lineToRelative(1.89f, -1.9f)
                close()
                moveTo(5f, 7.56f)
                verticalLineToRelative(1.73f)
                lineToRelative(-0.7f, 0.71f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -0.55f)
                lineTo(5f, 7.55f)
                close()
                moveTo(6f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _ShapeSubtract16!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeSubtract16: ImageVector? = null
