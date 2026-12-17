package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeQuick20: ImageVector
    get() {
        if (_CubeQuick20 != null) {
            return _CubeQuick20!!
        }
        _CubeQuick20 = ImageVector.Builder(
            name = "CubeQuick20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.81f, 4.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.38f, 0f)
                lineToRelative(3f, 1.54f)
                curveToRelative(0.5f, 0.26f, 0.81f, 0.77f, 0.81f, 1.33f)
                verticalLineToRelative(3.92f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.81f, 1.33f)
                lineToRelative(-3f, 1.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.38f, 0f)
                lineToRelative(-3f, -1.54f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 11.46f)
                verticalLineTo(7.54f)
                curveToRelative(0f, -0.56f, 0.31f, -1.07f, 0.81f, -1.33f)
                lineToRelative(3f, -1.54f)
                close()
                moveToRelative(-1.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, 0.68f)
                lineTo(13f, 9.3f)
                verticalLineToRelative(2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9.3f)
                lineToRelative(1.72f, -0.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.44f, -0.9f)
                lineToRelative(-1.78f, 0.9f)
                lineToRelative(-1.78f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0.23f)
                close()
                moveTo(3.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-1f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(1f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _CubeQuick20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeQuick20: ImageVector? = null
