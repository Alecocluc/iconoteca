package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsOutLineVertical: ImageVector
    get() {
        if (_ArrowsOutLineVertical != null) {
            return _ArrowsOutLineVertical!!
        }
        _ArrowsOutLineVertical = ImageVector.Builder(
            name = "ArrowsOutLineVertical",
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
                moveTo(104.49f, 56.48f)
                lineTo(116f, 45f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(45f)
                lineToRelative(11.51f, 11.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                close()
                moveToRelative(47f, 143f)
                lineTo(140f, 211f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(43f)
                lineToRelative(-11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
            }
        }.build()
        return _ArrowsOutLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineVertical: ImageVector? = null
