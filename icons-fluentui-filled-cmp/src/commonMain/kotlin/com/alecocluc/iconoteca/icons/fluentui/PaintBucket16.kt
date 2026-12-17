package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PaintBucket16: ImageVector
    get() {
        if (_PaintBucket16 != null) {
            return _PaintBucket16!!
        }
        _PaintBucket16 = ImageVector.Builder(
            name = "PaintBucket16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.84f)
                curveToRelative(-0.25f, 0.06f, -0.49f, 0.2f, -0.69f, 0.39f)
                lineTo(1.34f, 7.71f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.03f, 2.1f)
                lineToRelative(3.62f, 3.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.15f, 0.02f)
                lineToRelative(5.07f, -5.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineTo(8.43f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.43f, -0.3f)
                verticalLineTo(1.5f)
                close()
                moveTo(11.3f, 8f)
                horizontalLineTo(2.45f)
                lineTo(7f, 3.46f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-0.79f)
                lineToRelative(3.44f, 3.44f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.15f, 0.15f)
                close()
                moveToRelative(1.62f, 2.22f)
                arcToRelative(0.56f, 0.56f, 0f, false, false, -0.84f, 0f)
                lineToRelative(-1.15f, 1.32f)
                arcToRelative(2.09f, 2.09f, 0f, true, false, 3.14f, 0f)
                lineToRelative(-1.15f, -1.32f)
                close()
            }
        }.build()
        return _PaintBucket16!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket16: ImageVector? = null
