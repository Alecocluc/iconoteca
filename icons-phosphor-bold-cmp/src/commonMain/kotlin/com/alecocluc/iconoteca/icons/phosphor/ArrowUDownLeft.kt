package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowUDownLeft: ImageVector
    get() {
        if (_ArrowUDownLeft != null) {
            return _ArrowUDownLeft!!
        }
        _ArrowUDownLeft = ImageVector.Builder(
            name = "ArrowUDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 112f)
                arcToRelative(68.07f, 68.07f, 0f, false, true, -68f, 68f)
                horizontalLineTo(61f)
                lineToRelative(27.52f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(48f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                lineTo(61f, 156f)
                horizontalLineTo(168f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(88f)
                arcTo(68.07f, 68.07f, 0f, false, true, 236f, 112f)
                close()
            }
        }.build()
        return _ArrowUDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownLeft: ImageVector? = null
