package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCatchUp20: ImageVector
    get() {
        if (_DocumentCatchUp20 != null) {
            return _DocumentCatchUp20!!
        }
        _DocumentCatchUp20 = ImageVector.Builder(
            name = "DocumentCatchUp20",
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
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.34f, -0.83f)
                lineToRelative(0.04f, -0.07f)
                lineToRelative(1.24f, 2.98f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.72f, 0.1f)
                lineTo(11.93f, 13f)
                horizontalLineToRelative(0.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(11f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineToRelative(-0.04f, 0.07f)
                lineToRelative(-1.24f, -2.98f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.72f, -0.1f)
                lineTo(4.57f, 10f)
                horizontalLineTo(4f)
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
                moveTo(7.46f, 8.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, -0.03f)
                lineTo(5.18f, 11f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(1f, -2.02f)
                lineToRelative(2.09f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.9f, 0.02f)
                lineTo(11.32f, 12f)
                horizontalLineToRelative(1.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-1f, 2.02f)
                lineToRelative(-2.09f, -5f)
                close()
            }
        }.build()
        return _DocumentCatchUp20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCatchUp20: ImageVector? = null
