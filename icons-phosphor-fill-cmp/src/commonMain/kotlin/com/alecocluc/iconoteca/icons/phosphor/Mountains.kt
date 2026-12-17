package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Mountains: ImageVector
    get() {
        if (_Mountains != null) {
            return _Mountains!!
        }
        _Mountains = ImageVector.Builder(
            name = "Mountains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 52f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 136f, 52f)
                close()
                moveTo(255f, 204f)
                arcToRelative(8f, 8f, 0f, false, true, -6.95f, 4f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, -6.89f, -12.06f)
                lineTo(74.21f, 71.88f)
                arcToRelative(16f, 16f, 0f, false, true, 27.58f, 0f)
                lineTo(146.63f, 148f)
                lineToRelative(26.16f, -44.14f)
                arcTo(15.85f, 15.85f, 0f, false, true, 186.55f, 96f)
                horizontalLineToRelative(0f)
                arcToRelative(15.87f, 15.87f, 0f, false, true, 13.77f, 7.84f)
                lineToRelative(54.56f, 92.08f)
                arcTo(8f, 8f, 0f, false, true, 255f, 204f)
                close()
                moveTo(64.43f, 120f)
                horizontalLineToRelative(47.14f)
                lineTo(88f, 80f)
                close()
            }
        }.build()
        return _Mountains!!
    }

@Suppress("ObjectPropertyName")
private var _Mountains: ImageVector? = null
