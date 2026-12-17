package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowUDownLeft: ImageVector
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
                moveTo(228f, 112f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, 60f)
                horizontalLineTo(41.66f)
                lineToRelative(41.17f, 41.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(41.66f, 164f)
                horizontalLineTo(168f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(88f)
                arcTo(60.07f, 60.07f, 0f, false, true, 228f, 112f)
                close()
            }
        }.build()
        return _ArrowUDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownLeft: ImageVector? = null
