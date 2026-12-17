package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaperPlane: ImageVector
    get() {
        if (_PaperPlane != null) {
            return _PaperPlane!!
        }
        _PaperPlane = ImageVector.Builder(
            name = "PaperPlane",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.17f, 201.09f)
                lineTo(140.1f, 33.16f)
                arcToRelative(14f, 14f, 0f, false, false, -24.41f, 0f)
                lineToRelative(-95.88f, 168f)
                arcToRelative(14f, 14f, 0f, false, false, 16.85f, 20.05f)
                lineToRelative(90.48f, -31f)
                lineToRelative(0.07f, 0f)
                arcToRelative(2.11f, 2.11f, 0f, false, true, 1.42f, 0f)
                lineToRelative(90.64f, 31f)
                arcToRelative(14f, 14f, 0f, false, false, 16.9f, -20.07f)
                close()
                moveToRelative(-10.66f, 8.17f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, -2.28f, 0.57f)
                lineTo(134f, 179.3f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(59.21f)
                lineTo(32.7f, 209.86f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, -2.2f, -0.6f)
                arcToRelative(1.83f, 1.83f, 0f, false, true, -0.24f, -2.22f)
                lineTo(126.14f, 39f)
                arcToRelative(1.93f, 1.93f, 0f, false, true, 1.74f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, 1.78f, 1.07f)
                lineTo(225.73f, 207f)
                arcTo(1.86f, 1.86f, 0f, false, true, 225.51f, 209.26f)
                close()
            }
        }.build()
        return _PaperPlane!!
    }

@Suppress("ObjectPropertyName")
private var _PaperPlane: ImageVector? = null
