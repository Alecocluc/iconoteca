package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Needle: ImageVector
    get() {
        if (_Needle != null) {
            return _Needle!!
        }
        _Needle = ImageVector.Builder(
            name = "Needle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.28f, 43.72f)
                arcToRelative(40f, 40f, 0f, false, false, -56.56f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -2.23f, 4.3f)
                curveTo(120.69f, 123.28f, 36f, 208.73f, 34.36f, 210.33f)
                horizontalLineToRelative(0f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 11.32f)
                horizontalLineToRelative(0f)
                curveToRelative(0.86f, -0.87f, 86.83f, -86.31f, 138.32f, -95.15f)
                arcToRelative(8f, 8f, 0f, false, false, 4.3f, -2.23f)
                lineToRelative(24f, -24f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -56.56f)
                close()
                moveTo(189.66f, 77.66f)
                lineToRelative(-16f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _Needle!!
    }

@Suppress("ObjectPropertyName")
private var _Needle: ImageVector? = null
