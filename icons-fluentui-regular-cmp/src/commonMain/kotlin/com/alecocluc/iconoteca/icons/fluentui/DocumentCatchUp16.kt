package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentCatchUp16: ImageVector
    get() {
        if (_DocumentCatchUp16 != null) {
            return _DocumentCatchUp16!!
        }
        _DocumentCatchUp16 = ImageVector.Builder(
            name = "DocumentCatchUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(12f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineTo(9.65f, 1.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.59f, 1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.8f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.2f)
                lineTo(11.8f, 5f)
                close()
                moveTo(6.47f, 6.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.93f, -0.08f)
                lineTo(4.2f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(0.93f, -1.87f)
                lineToRelative(1.14f, 3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, 0.15f)
                lineTo(9.25f, 10f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.2f)
                lineToRelative(-0.9f, 1.2f)
                lineToRelative(-1.22f, -4.04f)
                close()
            }
        }.build()
        return _DocumentCatchUp16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCatchUp16: ImageVector? = null
