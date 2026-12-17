package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowUUpLeft: ImageVector
    get() {
        if (_ArrowUUpLeft != null) {
            return _ArrowUUpLeft!!
        }
        _ArrowUUpLeft = ImageVector.Builder(
            name = "ArrowUUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 144f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, 64f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                horizontalLineTo(51.31f)
                lineToRelative(34.35f, 34.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 85.66f, 45.66f)
                lineTo(51.31f, 80f)
                horizontalLineTo(168f)
                arcTo(64.07f, 64.07f, 0f, false, true, 232f, 144f)
                close()
            }
        }.build()
        return _ArrowUUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUUpLeft: ImageVector? = null
