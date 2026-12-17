package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SplitVertical: ImageVector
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
                moveTo(220f, 152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(140f)
                verticalLineToRelative(39f)
                lineToRelative(11.51f, -11.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 203f)
                verticalLineTo(164f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 152f)
                close()
                moveTo(48f, 116f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(53f)
                lineToRelative(11.51f, 11.52f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                lineTo(116f, 53f)
                verticalLineTo(92f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
            }
        }.build()
        return _SplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical: ImageVector? = null
