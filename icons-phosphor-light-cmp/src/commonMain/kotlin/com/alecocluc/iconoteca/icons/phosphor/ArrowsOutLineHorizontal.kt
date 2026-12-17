package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsOutLineHorizontal: ImageVector
    get() {
        if (_ArrowsOutLineHorizontal != null) {
            return _ArrowsOutLineHorizontal!!
        }
        _ArrowsOutLineHorizontal = ImageVector.Builder(
            name = "ArrowsOutLineHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 40f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(96f, 122f)
                horizontalLineTo(30.49f)
                lineToRelative(21.75f, -21.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(30.49f, 134f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(148.24f, 1.76f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(225.51f, 122f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(65.51f)
                lineToRelative(-21.75f, 21.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(32f, -32f)
                arcTo(6f, 6f, 0f, false, false, 244.24f, 123.76f)
                close()
            }
        }.build()
        return _ArrowsOutLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineHorizontal: ImageVector? = null
