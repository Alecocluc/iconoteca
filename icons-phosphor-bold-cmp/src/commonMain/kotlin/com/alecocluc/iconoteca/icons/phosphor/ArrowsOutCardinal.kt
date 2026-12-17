package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsOutCardinal: ImageVector
    get() {
        if (_ArrowsOutCardinal != null) {
            return _ArrowsOutCardinal!!
        }
        _ArrowsOutCardinal = ImageVector.Builder(
            name = "ArrowsOutCardinal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(87.51f, 64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(140f, 53f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(53f)
                lineTo(104.49f, 64.49f)
                arcTo(12f, 12f, 0f, false, true, 87.51f, 64.49f)
                close()
                moveToRelative(64f, 127f)
                lineTo(140f, 203f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(43f)
                lineToRelative(-11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
                moveToRelative(89f, -72f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(203f, 116f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(43f)
                lineToRelative(-11.52f, 11.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(32f, -32f)
                arcTo(12f, 12f, 0f, false, false, 240.49f, 119.51f)
                close()
                moveTo(53f, 140f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(53f)
                lineToRelative(11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(32f, 32f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                close()
            }
        }.build()
        return _ArrowsOutCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutCardinal: ImageVector? = null
