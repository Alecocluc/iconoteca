package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CheckCircle: ImageVector
    get() {
        if (_CheckCircle != null) {
            return _CheckCircle!!
        }
        _CheckCircle = ImageVector.Builder(
            name = "CheckCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176.49f, 95.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-56f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(112f, 143f)
                lineToRelative(47.51f, -47.52f)
                arcTo(12f, 12f, 0f, false, true, 176.49f, 95.51f)
                close()
                moveTo(236f, 128f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(84f, 84f, 0f, true, false, -84f, 84f)
                arcTo(84.09f, 84.09f, 0f, false, false, 212f, 128f)
                close()
            }
        }.build()
        return _CheckCircle!!
    }

@Suppress("ObjectPropertyName")
private var _CheckCircle: ImageVector? = null
