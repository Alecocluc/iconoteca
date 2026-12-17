package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBucket24: ImageVector
    get() {
        if (_PaintBucket24 != null) {
            return _PaintBucket24!!
        }
        _PaintBucket24 = ImageVector.Builder(
            name = "PaintBucket24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(3.5f)
                curveToRelative(-0.3f, 0.1f, -0.6f, 0.28f, -0.84f, 0.53f)
                lineToRelative(-6.88f, 6.88f)
                curveToRelative(-0.88f, 0.88f, -0.88f, 2.3f, 0f, 3.18f)
                lineToRelative(4.88f, 4.88f)
                curveToRelative(0.88f, 0.88f, 2.3f, 0.88f, 3.18f, 0f)
                lineToRelative(6.88f, -6.88f)
                curveToRelative(0.88f, -0.88f, 0.88f, -2.3f, 0f, -3.18f)
                lineToRelative(-4.88f, -4.88f)
                arcTo(2.24f, 2.24f, 0f, false, false, 12f, 3.5f)
                verticalLineTo(2.25f)
                close()
                moveToRelative(-8.16f, 9.72f)
                lineToRelative(6.66f, -6.66f)
                verticalLineToRelative(1.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.31f)
                lineToRelative(4.66f, 4.66f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-0.97f, 0.97f)
                horizontalLineTo(3.8f)
                lineToRelative(0.03f, -0.03f)
                close()
                moveToRelative(0.47f, 1.53f)
                horizontalLineToRelative(9.88f)
                lineToRelative(-4.41f, 4.4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-4.4f, -4.4f)
                close()
                moveToRelative(15.21f, 0.1f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, -1.54f, 0f)
                lineToRelative(-2f, 3.77f)
                arcToRelative(3.15f, 3.15f, 0f, true, false, 5.55f, 0f)
                lineToRelative(-2f, -3.77f)
                close()
                moveToRelative(-2.23f, 4.47f)
                lineToRelative(1.46f, -2.73f)
                lineToRelative(1.46f, 2.73f)
                arcToRelative(1.65f, 1.65f, 0f, true, true, -2.92f, 0f)
                close()
            }
        }.build()
        return _PaintBucket24!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket24: ImageVector? = null
