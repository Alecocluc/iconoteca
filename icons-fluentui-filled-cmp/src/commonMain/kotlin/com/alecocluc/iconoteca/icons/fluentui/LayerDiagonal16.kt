package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayerDiagonal16: ImageVector
    get() {
        if (_LayerDiagonal16 != null) {
            return _LayerDiagonal16!!
        }
        _LayerDiagonal16 = ImageVector.Builder(
            name = "LayerDiagonal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10.91f)
                verticalLineTo(6.62f)
                curveToRelative(0f, -0.97f, 0.57f, -1.86f, 1.45f, -2.26f)
                lineToRelative(4.5f, -2.08f)
                lineToRelative(0.03f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.07f, -1.14f)
                lineTo(2.5f, 3.01f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.3f)
                verticalLineToRelative(4.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2f, 1.4f)
                close()
                moveToRelative(3f, 2f)
                verticalLineTo(8.64f)
                curveToRelative(0f, -1f, 0.6f, -1.9f, 1.52f, -2.3f)
                lineTo(12f, 4.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, -1.3f)
                lineToRelative(-5f, 2.14f)
                curveToRelative(-0.54f, 0.23f, -0.9f, 0.77f, -0.9f, 1.37f)
                verticalLineToRelative(4.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2f, 1.41f)
                close()
                moveToRelative(6.9f, -7.79f)
                curveToRelative(1f, -0.42f, 2.1f, 0.3f, 2.1f, 1.38f)
                verticalLineToRelative(4.83f)
                curveToRelative(0f, 0.6f, -0.35f, 1.14f, -0.9f, 1.37f)
                lineToRelative(-5f, 2.17f)
                curveToRelative(-1f, 0.43f, -2.1f, -0.3f, -2.1f, -1.37f)
                verticalLineTo(8.64f)
                curveToRelative(0f, -0.6f, 0.36f, -1.14f, 0.9f, -1.37f)
                lineToRelative(5f, -2.15f)
                close()
            }
        }.build()
        return _LayerDiagonal16!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonal16: ImageVector? = null
