package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.XCircle: ImageVector
    get() {
        if (_XCircle != null) {
            return _XCircle!!
        }
        _XCircle = ImageVector.Builder(
            name = "XCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.49f, 104.49f)
                lineTo(145f, 128f)
                lineToRelative(23.52f, 23.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 145f)
                lineToRelative(-23.51f, 23.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(111f, 128f)
                lineTo(87.51f, 104.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 111f)
                lineToRelative(23.51f, -23.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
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
        return _XCircle!!
    }

@Suppress("ObjectPropertyName")
private var _XCircle: ImageVector? = null
