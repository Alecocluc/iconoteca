package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Function: ImageVector
    get() {
        if (_Function != null) {
            return _Function!!
        }
        _Function = ImageVector.Builder(
            name = "Function",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(170.71f)
                arcTo(20f, 20f, 0f, false, false, 151f, 68.42f)
                lineTo(142.38f, 116f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(138f)
                lineToRelative(-9.44f, 51.87f)
                arcTo(44f, 44f, 0f, false, true, 85.29f, 228f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(85.29f)
                arcTo(20f, 20f, 0f, false, false, 105f, 187.58f)
                lineTo(113.62f, 140f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(46f)
                lineToRelative(9.44f, -51.87f)
                arcTo(44f, 44f, 0f, false, true, 170.71f, 28f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 212f, 40f)
                close()
            }
        }.build()
        return _Function!!
    }

@Suppress("ObjectPropertyName")
private var _Function: ImageVector? = null
