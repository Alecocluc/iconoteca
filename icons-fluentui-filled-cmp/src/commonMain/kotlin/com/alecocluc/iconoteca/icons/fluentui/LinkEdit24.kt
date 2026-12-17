package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkEdit24: ImageVector
    get() {
        if (_LinkEdit24 != null) {
            return _LinkEdit24!!
        }
        _LinkEdit24 = ImageVector.Builder(
            name = "LinkEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6.78f)
                arcTo(5f, 5f, 0f, false, false, 7f, 15f)
                horizontalLineToRelative(2.12f)
                arcTo(1f, 1f, 0f, false, false, 9f, 13f)
                horizontalLineTo(6.82f)
                arcTo(3f, 3f, 0f, false, true, 7f, 7f)
                horizontalLineToRelative(2.12f)
                arcTo(1f, 1f, 0f, false, false, 10f, 6f)
                close()
                moveToRelative(12f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-2.12f)
                arcTo(1f, 1f, 0f, false, false, 15f, 7f)
                horizontalLineToRelative(2.17f)
                arcTo(3f, 3f, 0f, false, true, 20f, 10f)
                verticalLineTo(10f)
                curveToRelative(0.7f, 0.06f, 1.37f, 0.34f, 1.93f, 0.84f)
                curveToRelative(0.04f, -0.27f, 0.07f, -0.56f, 0.07f, -0.85f)
                close()
                moveToRelative(-4.23f, 0.64f)
                curveToRelative(-0.1f, 0.07f, -0.2f, 0.15f, -0.29f, 0.24f)
                arcToRelative(1f, 1f, 0f, false, true, -0.36f, 0.11f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -1.98f)
                lineTo(7f, 9f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0.77f, 1.64f)
                close()
                moveToRelative(0.33f, 1.03f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.34f, -0.6f, 0.78f, -0.71f, 1.25f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.52f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _LinkEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkEdit24: ImageVector? = null
