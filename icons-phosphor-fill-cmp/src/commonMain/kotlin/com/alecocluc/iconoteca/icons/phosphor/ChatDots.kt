package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChatDots: ImageVector
    get() {
        if (_ChatDots != null) {
            return _ChatDots!!
        }
        _ChatDots = ImageVector.Builder(
            name = "ChatDots",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(224f)
                arcToRelative(15.84f, 15.84f, 0f, false, false, 9.25f, 14.5f)
                arcTo(16.05f, 16.05f, 0f, false, false, 40f, 240f)
                arcToRelative(15.89f, 15.89f, 0f, false, false, 10.25f, -3.78f)
                arcToRelative(0.69f, 0.69f, 0f, false, false, 0.13f, -0.11f)
                lineTo(82.5f, 208f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 216f, 48f)
                close()
                moveTo(84f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 84f, 140f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 140f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 140f)
                close()
            }
        }.build()
        return _ChatDots!!
    }

@Suppress("ObjectPropertyName")
private var _ChatDots: ImageVector? = null
