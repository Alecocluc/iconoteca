package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sport20: ImageVector
    get() {
        if (_Sport20 != null) {
            return _Sport20!!
        }
        _Sport20 = ImageVector.Builder(
            name = "Sport20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.58f, 4.13f)
                arcToRelative(6f, 6f, 0f, false, true, 0.83f, 1.28f)
                arcToRelative(2f, 2f, 0f, false, true, -2.43f, 0.31f)
                lineToRelative(1.6f, -1.6f)
                close()
                moveToRelative(-0.7f, -0.71f)
                lineToRelative(-1.6f, 1.6f)
                arcToRelative(2f, 2f, 0f, false, true, 0.3f, -2.44f)
                arcToRelative(6f, 6f, 0f, false, true, 1.3f, 0.84f)
                close()
                moveTo(18f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, -0.21f, -1.59f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -3.53f, 0.04f)
                lineTo(13.21f, 7.5f)
                lineToRelative(3.8f, 3.8f)
                curveToRelative(0.63f, -0.94f, 0.99f, -2.08f, 0.99f, -3.3f)
                close()
                moveToRelative(-5f, -4f)
                curveToRelative(0f, -0.67f, 0.22f, -1.29f, 0.59f, -1.79f)
                arcToRelative(6f, 6f, 0f, false, false, -4.9f, 0.78f)
                lineToRelative(3.81f, 3.8f)
                lineToRelative(1.05f, -1.05f)
                arcTo(2.99f, 2.99f, 0f, false, true, 13f, 4f)
                close()
                moveToRelative(-1.3f, 5f)
                arcToRelative(8.97f, 8.97f, 0f, false, true, 2.2f, 4.7f)
                arcToRelative(6f, 6f, 0f, false, false, 2.49f, -1.6f)
                lineTo(12.5f, 8.2f)
                lineToRelative(-0.8f, 0.8f)
                close()
                moveToRelative(0.1f, -1.5f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -4.7f, -2.2f)
                arcTo(6f, 6f, 0f, false, true, 7.9f, 3.6f)
                lineToRelative(3.9f, 3.89f)
                close()
                moveTo(3.5f, 7f)
                curveTo(2.67f, 7f, 2f, 7.67f, 2f, 8.5f)
                verticalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(15f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(2.65f, 4.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Sport20!!
    }

@Suppress("ObjectPropertyName")
private var _Sport20: ImageVector? = null
