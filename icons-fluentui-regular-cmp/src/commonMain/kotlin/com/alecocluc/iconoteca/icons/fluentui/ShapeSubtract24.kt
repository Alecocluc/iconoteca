package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeSubtract24: ImageVector
    get() {
        if (_ShapeSubtract24 != null) {
            return _ShapeSubtract24!!
        }
        _ShapeSubtract24 = ImageVector.Builder(
            name = "ShapeSubtract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 5.25f)
                verticalLineToRelative(8f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, 0.56f, 1.82f)
                arcToRelative(3.27f, 3.27f, 0f, false, false, 2.4f, 1.42f)
                lineToRelative(0.29f, 0.01f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(16.5f)
                verticalLineTo(5.25f)
                arcToRelative(3.28f, 3.28f, 0f, false, false, -1.54f, -2.77f)
                arcToRelative(3.29f, 3.29f, 0f, false, false, -1.7f, -0.48f)
                horizontalLineTo(5.24f)
                close()
                moveToRelative(0.69f, 1.5f)
                lineTo(3.5f, 5.94f)
                verticalLineToRelative(-0.69f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(0.69f)
                close()
                moveTo(3.5f, 8.06f)
                lineTo(8.06f, 3.5f)
                horizontalLineToRelative(1.88f)
                lineTo(3.5f, 9.94f)
                verticalLineTo(8.06f)
                close()
                moveToRelative(8.56f, -4.56f)
                horizontalLineToRelative(1.19f)
                curveToRelative(0.2f, 0f, 0.4f, 0.04f, 0.59f, 0.1f)
                lineTo(9.8f, 7.64f)
                arcTo(3.26f, 3.26f, 0f, false, false, 7.64f, 9.8f)
                lineTo(3.6f, 13.84f)
                curveToRelative(-0.06f, -0.19f, -0.1f, -0.38f, -0.1f, -0.59f)
                verticalLineToRelative(-1.19f)
                lineToRelative(8.56f, -8.56f)
                close()
                moveToRelative(2.84f, 1.16f)
                curveToRelative(0.06f, 0.19f, 0.1f, 0.38f, 0.1f, 0.59f)
                verticalLineToRelative(1.19f)
                lineTo(13.94f, 7.5f)
                horizontalLineToRelative(-1.88f)
                lineToRelative(2.84f, -2.84f)
                close()
                moveToRelative(-7.4f, 7.4f)
                verticalLineToRelative(1.88f)
                lineTo(6.44f, 15f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.04f, -0.59f, -0.1f)
                lineToRelative(2.84f, -2.84f)
                close()
                moveTo(9f, 10.75f)
                curveTo(9f, 9.78f, 9.78f, 9f, 10.75f, 9f)
                horizontalLineToRelative(8f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _ShapeSubtract24!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeSubtract24: ImageVector? = null
