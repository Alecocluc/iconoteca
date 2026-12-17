package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCircleDownSplit20: ImageVector
    get() {
        if (_ArrowCircleDownSplit20 != null) {
            return _ArrowCircleDownSplit20!!
        }
        _ArrowCircleDownSplit20 = ImageVector.Builder(
            name = "ArrowCircleDownSplit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.8f, 12.41f)
                lineToRelative(-1.45f, 1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(5.2f, 12.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.59f, 0.58f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3.8f)
                lineToRelative(0.59f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.71f)
                lineToRelative(-1.44f, 1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.44f, -1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.59f, 0.58f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(3.3f)
                lineToRelative(0.59f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.71f)
                close()
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleDownSplit20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownSplit20: ImageVector? = null
