package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeUnion20: ImageVector
    get() {
        if (_ShapeUnion20 != null) {
            return _ShapeUnion20!!
        }
        _ShapeUnion20 = ImageVector.Builder(
            name = "ShapeUnion20",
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
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.3f, 13f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.5f, 18f)
                horizontalLineToRelative(6.22f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.27f, -2.28f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.01f, -0.21f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 7f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                arcToRelative(2.52f, 2.52f, 0f, false, false, -0.5f, -1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(6.65f, 1.15f)
                lineToRelative(-8f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-0.94f)
                lineTo(9.56f, 3f)
                horizontalLineToRelative(0.94f)
                curveToRelative(0.23f, 0f, 0.45f, 0.05f, 0.65f, 0.15f)
                close()
                moveToRelative(-7.3f, 8.7f)
                lineToRelative(8f, -8f)
                curveToRelative(0.1f, 0.2f, 0.15f, 0.42f, 0.15f, 0.65f)
                verticalLineToRelative(0.8f)
                lineTo(5.3f, 12f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.65f, -0.15f)
                close()
                moveTo(12f, 6.71f)
                verticalLineToRelative(0.79f)
                curveToRelative(0f, 0.21f, 0.13f, 0.4f, 0.32f, 0.47f)
                lineToRelative(-4.35f, 4.35f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7.5f, 12f)
                horizontalLineToRelative(-0.8f)
                lineTo(12f, 6.7f)
                close()
                moveTo(13.7f, 8f)
                horizontalLineToRelative(1.6f)
                lineTo(8f, 15.3f)
                verticalLineToRelative(-1.6f)
                lineTo(13.7f, 8f)
                close()
                moveToRelative(2.7f, 0.3f)
                curveToRelative(0.32f, 0.24f, 0.53f, 0.6f, 0.59f, 1f)
                lineTo(9.3f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1f, -0.59f)
                lineToRelative(8.1f, -8.1f)
                close()
                moveToRelative(0.6f, 2.4f)
                verticalLineToRelative(1.6f)
                lineTo(12.3f, 17f)
                horizontalLineToRelative(-1.6f)
                lineToRelative(6.3f, -6.3f)
                close()
                moveToRelative(0f, 3f)
                verticalLineToRelative(1.6f)
                lineTo(15.3f, 17f)
                horizontalLineToRelative(-1.6f)
                lineToRelative(3.3f, -3.3f)
                close()
                moveTo(3f, 8.15f)
                verticalLineTo(6.56f)
                lineTo(6.56f, 3f)
                horizontalLineToRelative(1.58f)
                lineTo(3f, 8.14f)
                close()
                moveToRelative(0f, -3f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(0.64f)
                lineTo(3f, 5.14f)
                close()
            }
        }.build()
        return _ShapeUnion20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeUnion20: ImageVector? = null
