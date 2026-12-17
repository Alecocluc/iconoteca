package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSquareUpRight20: ImageVector
    get() {
        if (_ArrowSquareUpRight20 != null) {
            return _ArrowSquareUpRight20!!
        }
        _ArrowSquareUpRight20 = ImageVector.Builder(
            name = "ArrowSquareUpRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(9.7f, 1.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.2f, -0.04f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-4.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(12f, 8.71f)
                verticalLineToRelative(3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.11f)
                close()
            }
        }.build()
        return _ArrowSquareUpRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareUpRight20: ImageVector? = null
