package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crown20: ImageVector
    get() {
        if (_Crown20 != null) {
            return _Crown20!!
        }
        _Crown20 = ImageVector.Builder(
            name = "Crown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(8.74f, 5.31f)
                lineTo(6.6f, 8.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, 0.14f)
                lineTo(3.86f, 7.12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.67f, 0.85f)
                lineTo(3.9f, 16f)
                curveToRelative(0.12f, 0.58f, 0.63f, 0.99f, 1.22f, 0.99f)
                horizontalLineToRelative(9.78f)
                curveToRelative(0.6f, 0f, 1.1f, -0.41f, 1.22f, -1f)
                lineToRelative(1.7f, -8.03f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.67f, -0.85f)
                lineTo(14f, 8.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.14f)
                lineTo(11.26f, 5.3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.53f, 0f)
                close()
                moveToRelative(1.26f, 0f)
                lineToRelative(2.6f, 3.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.86f, 0.42f)
                lineToRelative(2.34f, -1.17f)
                lineToRelative(-1.66f, 7.9f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, 0.19f)
                horizontalLineTo(5.11f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.2f)
                lineTo(3.2f, 7.91f)
                lineToRelative(2.34f, 1.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.86f, -0.42f)
                lineTo(10f, 5.31f)
                close()
            }
        }.build()
        return _Crown20!!
    }

@Suppress("ObjectPropertyName")
private var _Crown20: ImageVector? = null
