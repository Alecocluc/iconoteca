package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsInLineVertical: ImageVector
    get() {
        if (_ArrowsInLineVertical != null) {
            return _ArrowsInLineVertical!!
        }
        _ArrowsInLineVertical = ImageVector.Builder(
            name = "ArrowsInLineVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 128f)
                close()
                moveToRelative(-98.24f, -27.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(134f, 81.51f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(81.51f)
                lineTo(100.24f, 59.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
                moveToRelative(8.48f, 55.52f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                lineTo(122f, 174.49f)
                verticalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(174.49f)
                lineToRelative(21.76f, 21.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _ArrowsInLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineVertical: ImageVector? = null
