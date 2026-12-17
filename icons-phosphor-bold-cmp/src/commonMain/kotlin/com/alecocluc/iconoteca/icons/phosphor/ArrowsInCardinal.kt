package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsInCardinal: ImageVector
    get() {
        if (_ArrowsInCardinal != null) {
            return _ArrowsInCardinal!!
        }
        _ArrowsInCardinal = ImageVector.Builder(
            name = "ArrowsInCardinal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(87.51f, 72.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 67f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(67f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                close()
                moveToRelative(49f, 79f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(116f, 189f)
                verticalLineToRelative(43f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(189f)
                lineToRelative(11.51f, 11.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(232f, 116f)
                horizontalLineTo(189f)
                lineToRelative(11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(189f, 140f)
                horizontalLineToRelative(43f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-127.51f, 3.51f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(67f, 116f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(67f)
                lineTo(55.51f, 151.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(32f, -32f)
                arcTo(12f, 12f, 0f, false, false, 104.49f, 119.51f)
                close()
            }
        }.build()
        return _ArrowsInCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInCardinal: ImageVector? = null
