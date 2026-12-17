package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeTree20: ImageVector
    get() {
        if (_CubeTree20 != null) {
            return _CubeTree20!!
        }
        _CubeTree20 = ImageVector.Builder(
            name = "CubeTree20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.57f, 2.07f)
                curveToRelative(0.28f, -0.09f, 0.58f, -0.09f, 0.86f, 0f)
                lineToRelative(2.85f, 0.85f)
                arcToRelative(1f, 1f, 0f, false, true, 0.72f, 0.95f)
                verticalLineToRelative(4.26f)
                arcToRelative(1f, 1f, 0f, false, true, -0.72f, 0.96f)
                lineToRelative(-2.79f, 0.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.01f, 0.08f)
                verticalLineToRelative(1f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.05f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.08f)
                lineToRelative(-2.78f, -0.83f)
                arcTo(1f, 1f, 0f, false, true, 6f, 8.13f)
                verticalLineTo(3.87f)
                arcToRelative(1f, 1f, 0f, false, true, 0.72f, -0.95f)
                lineToRelative(2.85f, -0.85f)
                close()
                moveToRelative(-0.91f, 2.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, 0.95f)
                lineToRelative(1.16f, 0.38f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5.86f)
                lineToRelative(1.16f, -0.38f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.32f, -0.95f)
                lineTo(10f, 4.97f)
                lineToRelative(-1.34f, -0.44f)
                close()
            }
        }.build()
        return _CubeTree20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeTree20: ImageVector? = null
