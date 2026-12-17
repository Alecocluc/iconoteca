package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCube20: ImageVector
    get() {
        if (_DocumentCube20 != null) {
            return _DocumentCube20!!
        }
        _DocumentCube20 = ImageVector.Builder(
            name = "DocumentCube20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9.33f)
                arcToRelative(2f, 2f, 0f, false, false, 0.67f, -1.5f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.1f, -1.79f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.8f, 0f)
                lineToRelative(-0.1f, 0.05f)
                verticalLineTo(3.5f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                lineTo(11f, 2.25f)
                close()
                moveToRelative(-5.55f, 7.86f)
                lineToRelative(3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, 0.89f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.55f, 0.9f)
                lineToRelative(-3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, 0f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.55f, -0.9f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, -0.9f)
                lineToRelative(3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 0f)
                close()
                moveTo(2.7f, 12.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineToRelative(2.2f, 0.94f)
                verticalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-2.67f)
                lineToRelative(2.2f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.92f)
                lineToRelative(-2.3f, 0.99f)
                lineToRelative(-2.3f, -1f)
                close()
            }
        }.build()
        return _DocumentCube20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCube20: ImageVector? = null
