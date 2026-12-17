package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeLink20: ImageVector
    get() {
        if (_CubeLink20 != null) {
            return _CubeLink20!!
        }
        _CubeLink20 = ImageVector.Builder(
            name = "CubeLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 2.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.57f, 0.23f, 0.94f, 0.78f, 0.94f, 1.4f)
                verticalLineToRelative(5.85f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, -0.5f, -0.03f)
                horizontalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.73f, 5.68f)
                curveToRelative(-0.69f, 0.16f, -1.41f, 0.1f, -2.07f, -0.16f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, -1.4f)
                verticalLineTo(6.18f)
                curveToRelative(0f, -0.62f, 0.37f, -1.17f, 0.94f, -1.4f)
                lineToRelative(5.76f, -2.3f)
                close()
                moveToRelative(-3f, 3.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, 0.92f)
                lineToRelative(4.2f, 1.86f)
                verticalLineToRelative(4.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.82f)
                lineToRelative(4.2f, -1.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.92f)
                lineTo(10f, 7.95f)
                lineToRelative(-4.3f, -1.9f)
                close()
                moveTo(13.5f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(17f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _CubeLink20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeLink20: ImageVector? = null
