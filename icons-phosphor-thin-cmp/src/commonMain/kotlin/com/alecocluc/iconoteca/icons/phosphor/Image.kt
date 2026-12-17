package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Image: ImageVector
    get() {
        if (_Image != null) {
            return _Image!!
        }
        _Image = ImageVector.Builder(
            name = "Image",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveTo(40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(168.4f)
                lineToRelative(-32.89f, -32.89f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-22.83f, 22.83f)
                lineToRelative(-46.82f, -46.83f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(36f, 159f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 40f, 52f)
                close()
                moveTo(36f, 200f)
                verticalLineTo(170.34f)
                lineToRelative(53.17f, -53.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(181.66f, 204f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 200f)
                close()
                moveToRelative(180f, 4f)
                horizontalLineTo(193f)
                lineToRelative(-40f, -40f)
                lineToRelative(22.83f, -22.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(220f, 179.71f)
                verticalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 216f, 204f)
                close()
                moveTo(148f, 100f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 148f, 100f)
                close()
            }
        }.build()
        return _Image!!
    }

@Suppress("ObjectPropertyName")
private var _Image: ImageVector? = null
