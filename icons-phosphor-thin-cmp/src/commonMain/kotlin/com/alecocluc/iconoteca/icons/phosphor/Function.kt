package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Function: ImageVector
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
                moveTo(204f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(170.71f)
                arcToRelative(28f, 28f, 0f, false, false, -27.55f, 23f)
                lineToRelative(-10.37f, 57f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(131.34f)
                lineToRelative(-10.63f, 58.44f)
                arcTo(36f, 36f, 0f, false, true, 85.29f, 220f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(85.29f)
                arcToRelative(28f, 28f, 0f, false, false, 27.55f, -23f)
                lineToRelative(10.37f, -57f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(52.66f)
                lineToRelative(10.63f, -58.44f)
                arcTo(36f, 36f, 0f, false, true, 170.71f, 36f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 40f)
                close()
            }
        }.build()
        return _Function!!
    }

@Suppress("ObjectPropertyName")
private var _Function: ImageVector? = null
