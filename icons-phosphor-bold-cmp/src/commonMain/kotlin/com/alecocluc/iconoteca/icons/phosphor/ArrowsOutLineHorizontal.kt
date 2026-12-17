package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsOutLineHorizontal: ImageVector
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
                moveTo(140f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(88f, 116f)
                horizontalLineTo(45f)
                lineToRelative(11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(45f, 140f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(160.49f, 3.51f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(211f, 116f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(43f)
                lineToRelative(-11.52f, 11.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(32f, -32f)
                arcTo(12f, 12f, 0f, false, false, 248.49f, 119.51f)
                close()
            }
        }.build()
        return _ArrowsOutLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineHorizontal: ImageVector? = null
