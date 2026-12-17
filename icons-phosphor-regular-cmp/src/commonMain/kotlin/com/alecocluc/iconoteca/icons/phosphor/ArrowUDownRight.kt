package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowUDownRight: ImageVector
    get() {
        if (_ArrowUDownRight != null) {
            return _ArrowUDownRight!!
        }
        _ArrowUDownRight = ImageVector.Builder(
            name = "ArrowUDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 173.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(204.69f, 176f)
                horizontalLineTo(88f)
                arcTo(64f, 64f, 0f, false, true, 88f, 48f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, 96f)
                horizontalLineTo(204.69f)
                lineToRelative(-34.35f, -34.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 173.66f)
                close()
            }
        }.build()
        return _ArrowUDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownRight: ImageVector? = null
