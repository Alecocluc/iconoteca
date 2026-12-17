package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FastForwardCircle: ImageVector
    get() {
        if (_FastForwardCircle != null) {
            return _FastForwardCircle!!
        }
        _FastForwardCircle = ImageVector.Builder(
            name = "FastForwardCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(60.59f, 110.55f)
                lineToRelative(-40f, 28f)
                arcTo(8f, 8f, 0f, false, true, 136f, 156f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, -3.41f, 6.55f)
                lineToRelative(-40f, 28f)
                arcTo(8f, 8f, 0f, false, true, 80f, 156f)
                verticalLineTo(100f)
                arcToRelative(8f, 8f, 0f, false, true, 12.59f, -6.55f)
                lineToRelative(40f, 28f)
                arcTo(8f, 8f, 0f, false, true, 136f, 128f)
                verticalLineTo(100f)
                arcToRelative(8f, 8f, 0f, false, true, 12.59f, -6.55f)
                lineToRelative(40f, 28f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 13.1f)
                close()
            }
        }.build()
        return _FastForwardCircle!!
    }

@Suppress("ObjectPropertyName")
private var _FastForwardCircle: ImageVector? = null
