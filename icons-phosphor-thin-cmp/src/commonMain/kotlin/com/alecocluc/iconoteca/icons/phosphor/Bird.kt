package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bird: ImageVector
    get() {
        if (_Bird != null) {
            return _Bird!!
        }
        _Bird = ImageVector.Builder(
            name = "Bird",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 68f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 172f, 68f)
                close()
                moveToRelative(-55.07f, 65.44f)
                lineToRelative(-40f, 48f)
                arcToRelative(4f, 4f, 0f, false, false, 0.51f, 5.63f)
                arcTo(3.94f, 3.94f, 0f, false, false, 80f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, 3.07f, -1.44f)
                lineToRelative(40f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, -6.14f, -5.12f)
                close()
                moveTo(236f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, -1.78f, 3.33f)
                lineTo(212f, 98.14f)
                verticalLineTo(120f)
                arcTo(100.11f, 100.11f, 0f, false, true, 112f, 220f)
                horizontalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, -3.12f, -6.5f)
                lineTo(100f, 94.6f)
                verticalLineTo(76f)
                arcTo(56f, 56f, 0f, false, true, 209.79f, 60.39f)
                lineToRelative(24.43f, 16.28f)
                arcTo(4f, 4f, 0f, false, true, 236f, 80f)
                close()
                moveToRelative(-11.21f, 0f)
                lineTo(204.11f, 66.22f)
                arcToRelative(4.08f, 4.08f, 0f, false, true, -1.65f, -2.33f)
                arcTo(48f, 48f, 0f, false, false, 108f, 76f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -0.88f, 2.5f)
                lineTo(16.32f, 212f)
                horizontalLineTo(112f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, 92f, -92f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 1.78f, -3.33f)
                close()
            }
        }.build()
        return _Bird!!
    }

@Suppress("ObjectPropertyName")
private var _Bird: ImageVector? = null
