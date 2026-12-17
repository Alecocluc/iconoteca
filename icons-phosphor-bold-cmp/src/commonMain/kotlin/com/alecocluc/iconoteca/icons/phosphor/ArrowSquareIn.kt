package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowSquareIn: ImageVector
    get() {
        if (_ArrowSquareIn != null) {
            return _ArrowSquareIn!!
        }
        _ArrowSquareIn = ImageVector.Builder(
            name = "ArrowSquareIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(165f)
                lineTo(48.49f, 224.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(91f, 148f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                arcTo(12f, 12f, 0f, false, true, 132f, 136f)
                close()
                moveTo(208f, 28f)
                horizontalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 60f, 48f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                verticalLineTo(172f)
                horizontalLineTo(164f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
            }
        }.build()
        return _ArrowSquareIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareIn: ImageVector? = null
