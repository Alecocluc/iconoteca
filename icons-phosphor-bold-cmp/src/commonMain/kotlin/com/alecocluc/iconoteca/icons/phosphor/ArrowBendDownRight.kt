package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowBendDownRight: ImageVector
    get() {
        if (_ArrowBendDownRight != null) {
            return _ArrowBendDownRight!!
        }
        _ArrowBendDownRight = ImageVector.Builder(
            name = "ArrowBendDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 160.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(195f, 164f)
                horizontalLineTo(128f)
                arcTo(108.12f, 108.12f, 0f, false, true, 20f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, 84f, 84f)
                horizontalLineToRelative(67f)
                lineToRelative(-27.52f, -27.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 160.49f)
                close()
            }
        }.build()
        return _ArrowBendDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownRight: ImageVector? = null
