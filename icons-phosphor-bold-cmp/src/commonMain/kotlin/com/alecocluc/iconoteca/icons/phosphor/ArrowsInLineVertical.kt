package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsInLineVertical: ImageVector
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
                moveTo(228f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 128f)
                close()
                moveTo(119.51f, 96.49f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(140f, 59f)
                verticalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(59f)
                lineTo(104.49f, 47.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                close()
                moveToRelative(17f, 63f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(116f, 197f)
                verticalLineToRelative(43f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(197f)
                lineToRelative(11.51f, 11.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _ArrowsInLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineVertical: ImageVector? = null
