package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipHorizontal32: ImageVector
    get() {
        if (_FlipHorizontal32 != null) {
            return _FlipHorizontal32!!
        }
        _FlipHorizontal32 = ImageVector.Builder(
            name = "FlipHorizontal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.8f, 27.43f)
                curveToRelative(-0.23f, 0.36f, -0.63f, 0.57f, -1.05f, 0.57f)
                horizontalLineToRelative(-10.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.4f, -0.51f)
                lineToRelative(10.5f, 23.5f)
                curveToRelative(0.16f, 0.39f, 0.13f, 0.83f, -0.1f, 1.19f)
                close()
                moveTo(19.5f, 9.11f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(7.32f)
                lineTo(19.5f, 9.11f)
                close()
                moveTo(3f, 28f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.42f)
                lineToRelative(11f, -24f)
                arcTo(1f, 1f, 0f, false, true, 15f, 3f)
                verticalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _FlipHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal32: ImageVector? = null
