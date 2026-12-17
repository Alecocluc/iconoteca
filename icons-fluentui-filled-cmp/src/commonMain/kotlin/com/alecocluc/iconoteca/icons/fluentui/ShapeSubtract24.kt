package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeSubtract24: ImageVector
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
                moveTo(3f, 2.9f)
                curveToRelative(-0.62f, 0.6f, -1f, 1.43f, -1f, 2.35f)
                verticalLineToRelative(8f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, 0.56f, 1.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 2.69f, 1.43f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(16.5f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.87f, 0f, -1.67f, 0.34f, -2.25f, 0.9f)
                close()
                moveToRelative(6f, 7.85f)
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
