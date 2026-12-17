package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBucket20: ImageVector
    get() {
        if (_PaintBucket20 != null) {
            return _PaintBucket20!!
        }
        _PaintBucket20 = ImageVector.Builder(
            name = "PaintBucket20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(4f)
                curveToRelative(-0.2f, 0.07f, -0.4f, 0.19f, -0.56f, 0.35f)
                lineTo(2.35f, 9.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineTo(6.7f, 15.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(5.09f, -5.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineTo(9.56f, 4.35f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 4f)
                verticalLineTo(2.5f)
                close()
                moveTo(8f, 5.2f)
                verticalLineToRelative(1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5.2f)
                lineToRelative(4.19f, 4.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.08f, 0.6f)
                horizontalLineTo(3.2f)
                lineTo(8f, 5.2f)
                close()
                moveToRelative(-0.6f, 9.99f)
                lineTo(3.2f, 11f)
                horizontalLineToRelative(9.1f)
                lineToRelative(-4.2f, 4.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                close()
                moveToRelative(8.62f, -3.8f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -1.04f, 0f)
                lineToRelative(-1.65f, 2.83f)
                arcToRelative(2.51f, 2.51f, 0f, true, false, 4.34f, 0f)
                lineToRelative(-1.65f, -2.83f)
                close()
                moveToRelative(-1.82f, 3.34f)
                lineToRelative(1.3f, -2.24f)
                lineToRelative(1.3f, 2.24f)
                arcToRelative(1.51f, 1.51f, 0f, true, true, -2.6f, 0f)
                close()
            }
        }.build()
        return _PaintBucket20!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket20: ImageVector? = null
