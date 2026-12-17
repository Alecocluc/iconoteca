package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SplitVertical: ImageVector
    get() {
        if (_SplitVertical != null) {
            return _SplitVertical!!
        }
        _SplitVertical = ImageVector.Builder(
            name = "SplitVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(134f)
                verticalLineToRelative(59.51f)
                lineToRelative(21.76f, -21.75f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(122f, 217.51f)
                verticalLineTo(158f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(208f)
                arcTo(6f, 6f, 0f, false, true, 214f, 152f)
                close()
                moveTo(48f, 110f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(38.49f)
                lineToRelative(21.76f, 21.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                lineTo(122f, 38.49f)
                verticalLineTo(98f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
        }.build()
        return _SplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical: ImageVector? = null
