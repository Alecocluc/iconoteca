package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PaintBucket: ImageVector
    get() {
        if (_PaintBucket != null) {
            return _PaintBucket!!
        }
        _PaintBucket = ImageVector.Builder(
            name = "PaintBucket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 204f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                curveToRelative(0f, -23.57f, 22.06f, -41.49f, 23f, -42.25f)
                arcToRelative(8f, 8f, 0f, false, true, 10f, 0f)
                curveTo(233.94f, 162.51f, 256f, 180.43f, 256f, 204f)
                close()
                moveTo(132.49f, 124.49f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 0f)
                arcTo(12f, 12f, 0f, false, false, 132.49f, 124.49f)
                close()
                moveToRelative(97.17f, -6.66f)
                lineTo(122.17f, 10.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 0f)
                lineTo(70.25f, 51f)
                lineToRelative(40.43f, 40.42f)
                arcToRelative(28f, 28f, 0f, true, true, -11.31f, 11.32f)
                lineTo(58.94f, 62.26f)
                lineTo(15f, 106.17f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, 33.94f)
                lineTo(99.89f, 225f)
                arcToRelative(24f, 24f, 0f, false, false, 33.94f, 0f)
                lineToRelative(95.83f, -95.83f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 117.83f)
                close()
                moveToRelative(-184f, -91.49f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 37.66f)
                lineToRelative(24.6f, 24.6f)
                lineTo(70.25f, 51f)
                close()
            }
        }.build()
        return _PaintBucket!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket: ImageVector? = null
