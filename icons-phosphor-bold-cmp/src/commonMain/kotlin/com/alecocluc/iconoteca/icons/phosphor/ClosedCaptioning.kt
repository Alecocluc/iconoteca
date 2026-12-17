package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ClosedCaptioning: ImageVector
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
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 224f, 44f)
                close()
                moveToRelative(-4f, 144f)
                horizontalLineTo(36f)
                verticalLineTo(68f)
                horizontalLineTo(220f)
                close()
                moveTo(52f, 128f)
                arcToRelative(44f, 44f, 0f, false, true, 66f, -38.11f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 20.78f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 34.66f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 20.77f)
                arcTo(44f, 44f, 0f, false, true, 52f, 128f)
                close()
                moveToRelative(80f, 0f)
                arcToRelative(44f, 44f, 0f, false, true, 66f, -38.11f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 20.78f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 34.66f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 20.77f)
                arcTo(44f, 44f, 0f, false, true, 132f, 128f)
                close()
            }
        }.build()
        return _ClosedCaptioning!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptioning: ImageVector? = null
