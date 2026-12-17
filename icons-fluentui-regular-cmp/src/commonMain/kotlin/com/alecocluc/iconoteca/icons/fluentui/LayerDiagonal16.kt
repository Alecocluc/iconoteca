package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayerDiagonal16: ImageVector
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
                moveTo(7.3f, 2.04f)
                curveToRelative(0.33f, -0.14f, 0.7f, 0.1f, 0.7f, 0.46f)
                verticalLineToRelative(0.22f)
                lineToRelative(0.95f, -0.44f)
                lineToRelative(0.03f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.07f, -1.14f)
                lineTo(2.5f, 3.01f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.3f)
                verticalLineToRelative(4.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2f, 1.4f)
                verticalLineTo(9.83f)
                lineToRelative(-0.3f, 0.13f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 9.5f)
                verticalLineTo(5.3f)
                curveToRelative(0f, -0.6f, 0.36f, -1.14f, 0.9f, -1.37f)
                lineToRelative(4.4f, -1.89f)
                close()
                moveToRelative(3f, 2f)
                curveToRelative(0.33f, -0.14f, 0.7f, 0.1f, 0.7f, 0.46f)
                verticalLineToRelative(0.35f)
                lineToRelative(1f, -0.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, -1.3f)
                lineToRelative(-5f, 2.14f)
                curveToRelative(-0.54f, 0.23f, -0.9f, 0.77f, -0.9f, 1.37f)
                verticalLineToRelative(4.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2f, 1.41f)
                verticalLineToRelative(-1.08f)
                lineToRelative(-0.3f, 0.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.46f)
                verticalLineTo(6.64f)
                curveToRelative(0f, -0.2f, 0.12f, -0.38f, 0.3f, -0.46f)
                lineToRelative(5f, -2.14f)
                close()
                moveTo(15f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, -1.38f)
                lineToRelative(-5f, 2.15f)
                curveToRelative(-0.54f, 0.23f, -0.9f, 0.77f, -0.9f, 1.37f)
                verticalLineToRelative(4.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.37f)
                lineToRelative(5f, -2.17f)
                curveToRelative(0.55f, -0.23f, 0.9f, -0.77f, 0.9f, -1.37f)
                verticalLineTo(6.5f)
                close()
                moveToRelative(-1.7f, -0.46f)
                curveToRelative(0.33f, -0.14f, 0.7f, 0.1f, 0.7f, 0.46f)
                verticalLineToRelative(4.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.3f, 0.46f)
                lineToRelative(-5f, 2.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.46f)
                verticalLineTo(8.64f)
                curveToRelative(0f, -0.2f, 0.12f, -0.38f, 0.3f, -0.46f)
                lineToRelative(5f, -2.14f)
                close()
            }
        }.build()
        return _LayerDiagonal16!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonal16: ImageVector? = null
