package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeSubtract20: ImageVector
    get() {
        if (_ShapeSubtract20 != null) {
            return _ShapeSubtract20!!
        }
        _ShapeSubtract20 = ImageVector.Builder(
            name = "ShapeSubtract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(10.56f)
                curveToRelative(0.01f, 0.48f, 0.16f, 0.94f, 0.41f, 1.32f)
                lineToRelative(0.02f, 0.02f)
                arcTo(2.52f, 2.52f, 0f, false, false, 4.3f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 7f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -0.41f, -1.38f)
                lineToRelative(-0.02f, -0.02f)
                arcTo(2.51f, 2.51f, 0f, false, false, 10.51f, 2f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(0.64f, 1f)
                lineTo(3f, 5.14f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(0.64f)
                close()
                moveTo(3f, 6.56f)
                lineTo(6.56f, 3f)
                horizontalLineToRelative(1.58f)
                lineTo(3f, 8.14f)
                verticalLineTo(6.56f)
                close()
                moveTo(9.56f, 3f)
                horizontalLineToRelative(0.94f)
                curveToRelative(0.23f, 0f, 0.45f, 0.05f, 0.65f, 0.15f)
                lineToRelative(-8f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-0.94f)
                lineTo(9.56f, 3f)
                close()
                moveToRelative(2.3f, 0.85f)
                curveToRelative(0.09f, 0.2f, 0.14f, 0.42f, 0.14f, 0.65f)
                verticalLineToRelative(0.8f)
                lineTo(10.3f, 7f)
                horizontalLineToRelative(-0.8f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.07f, -1f, 0.2f)
                lineToRelative(3.35f, -3.35f)
                close()
                moveTo(7.2f, 8.5f)
                curveToRelative(-0.14f, 0.3f, -0.21f, 0.64f, -0.21f, 1f)
                verticalLineToRelative(0.8f)
                lineTo(5.3f, 12f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.15f)
                lineTo(7.21f, 8.5f)
                close()
                moveToRelative(0.79f, 1f)
                curveTo(8f, 8.67f, 8.67f, 8f, 9.5f, 8f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8f, 15.5f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ShapeSubtract20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeSubtract20: ImageVector? = null
