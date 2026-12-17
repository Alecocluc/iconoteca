package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsOutCardinal: ImageVector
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
                moveTo(91.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(32f, 32f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(134f, 38.49f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(38.49f)
                lineTo(100.24f, 60.24f)
                arcTo(6f, 6f, 0f, false, true, 91.76f, 60.24f)
                close()
                moveToRelative(64f, 135.52f)
                lineTo(134f, 217.51f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(57.51f)
                lineToRelative(-21.76f, -21.75f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
                moveToRelative(80.48f, -72f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(217.51f, 122f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(57.51f)
                lineToRelative(-21.75f, 21.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(32f, -32f)
                arcTo(6f, 6f, 0f, false, false, 236.24f, 123.76f)
                close()
                moveTo(38.49f, 134f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(38.49f)
                lineToRelative(21.75f, -21.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _ArrowsOutCardinal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutCardinal: ImageVector? = null
