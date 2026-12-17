package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowUDownRight: ImageVector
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
                moveTo(232.49f, 176.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(195f, 180f)
                horizontalLineTo(88f)
                arcTo(68f, 68f, 0f, false, true, 88f, 44f)
                horizontalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(88f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, 88f)
                horizontalLineTo(195f)
                lineToRelative(-27.52f, -27.51f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 176.49f)
                close()
            }
        }.build()
        return _ArrowUDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownRight: ImageVector? = null
