package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TextB: ImageVector
    get() {
        if (_TextB != null) {
            return _TextB!!
        }
        _TextB = ImageVector.Builder(
            name = "TextB",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 156f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(96f)
                verticalLineTo(136f)
                horizontalLineToRelative(52f)
                arcTo(20f, 20f, 0f, false, true, 168f, 156f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(184f, 156f)
                arcToRelative(36f, 36f, 0f, false, false, -18f, -31.15f)
                arcTo(36f, 36f, 0f, false, false, 140f, 64f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(60f)
                arcTo(36f, 36f, 0f, false, false, 184f, 156f)
                close()
                moveToRelative(-24f, -56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(96f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(44f)
                arcTo(20f, 20f, 0f, false, false, 160f, 100f)
                close()
            }
        }.build()
        return _TextB!!
    }

@Suppress("ObjectPropertyName")
private var _TextB: ImageVector? = null
