package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ClosedCaptioning: ImageVector
    get() {
        if (_ClosedCaptioning != null) {
            return _ClosedCaptioning!!
        }
        _ClosedCaptioning = ImageVector.Builder(
            name = "ClosedCaptioning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 224f, 52f)
                close()
                moveToRelative(4f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(115.46f, 153.71f)
                arcToRelative(4f, 4f, 0f, false, true, -1.46f, 5.47f)
                arcToRelative(36f, 36f, 0f, true, true, 0f, -62.36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 6.92f)
                arcToRelative(28f, 28f, 0f, true, false, 0f, 48.52f)
                arcTo(4f, 4f, 0f, false, true, 115.46f, 153.71f)
                close()
                moveToRelative(80f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -1.46f, 5.47f)
                arcToRelative(36f, 36f, 0f, true, true, 0f, -62.36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 6.92f)
                arcToRelative(28f, 28f, 0f, true, false, 0f, 48.52f)
                arcTo(4f, 4f, 0f, false, true, 195.46f, 153.71f)
                close()
            }
        }.build()
        return _ClosedCaptioning!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptioning: ImageVector? = null
