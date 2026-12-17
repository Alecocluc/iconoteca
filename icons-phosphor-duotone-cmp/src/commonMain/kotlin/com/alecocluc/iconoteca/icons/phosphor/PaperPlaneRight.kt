package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PaperPlaneRight: ImageVector
    get() {
        if (_PaperPlaneRight != null) {
            return _PaperPlaneRight!!
        }
        _PaperPlaneRight = ImageVector.Builder(
            name = "PaperPlaneRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(219.91f, 134.86f)
                lineTo(51.93f, 231f)
                arcToRelative(8f, 8f, 0f, false, true, -11.44f, -9.67f)
                lineToRelative(31f, -90.71f)
                arcToRelative(7.89f, 7.89f, 0f, false, false, 0f, -5.38f)
                lineToRelative(-31f, -90.47f)
                arcToRelative(8f, 8f, 0f, false, true, 11.44f, -9.67f)
                lineToRelative(168f, 95.85f)
                arcTo(8f, 8f, 0f, false, true, 219.91f, 134.86f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.87f, 114f)
                lineToRelative(-168f, -95.89f)
                arcTo(16f, 16f, 0f, false, false, 32.93f, 37.32f)
                lineToRelative(31f, 90.47f)
                arcToRelative(0.42f, 0.42f, 0f, false, false, 0f, 0.1f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0f, 0.1f)
                lineToRelative(-31f, 90.67f)
                arcTo(16f, 16f, 0f, false, false, 48f, 240f)
                arcToRelative(16.14f, 16.14f, 0f, false, false, 7.92f, -2.1f)
                lineToRelative(167.91f, -96.05f)
                arcToRelative(16f, 16f, 0f, false, false, 0.05f, -27.89f)
                close()
                moveTo(48f, 224f)
                lineToRelative(0f, -0.09f)
                lineTo(78.14f, 136f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(78.22f)
                lineTo(48.06f, 32.12f)
                lineTo(48f, 32f)
                lineToRelative(168f, 95.83f)
                close()
            }
        }.build()
        return _PaperPlaneRight!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlaneRight: ImageVector? = null
