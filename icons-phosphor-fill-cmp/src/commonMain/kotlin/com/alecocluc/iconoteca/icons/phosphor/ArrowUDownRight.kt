package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowUDownRight: ImageVector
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
                arcTo(8f, 8f, 0f, false, true, 168f, 216f)
                verticalLineTo(176f)
                horizontalLineTo(88f)
                arcTo(64f, 64f, 0f, false, true, 88f, 48f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(88f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, 96f)
                horizontalLineToRelative(80f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 173.66f)
                close()
            }
        }.build()
        return _ArrowUDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownRight: ImageVector? = null
