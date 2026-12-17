package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Power: ImageVector
    get() {
        if (_Power != null) {
            return _Power!!
        }
        _Power = ImageVector.Builder(
            name = "Power",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 128f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(57.28f, -77f)
                arcTo(6f, 6f, 0f, false, false, 172.72f, 61f)
                curveTo(196.41f, 76.47f, 210f, 100.88f, 210f, 128f)
                arcToRelative(82f, 82f, 0f, false, true, -164f, 0f)
                curveToRelative(0f, -27.12f, 13.59f, -51.53f, 37.28f, -67f)
                arcTo(6f, 6f, 0f, false, false, 76.72f, 51f)
                curveTo(49.57f, 68.68f, 34f, 96.75f, 34f, 128f)
                arcToRelative(94f, 94f, 0f, false, false, 188f, 0f)
                curveTo(222f, 96.75f, 206.43f, 68.68f, 179.28f, 51f)
                close()
            }
        }.build()
        return _Power!!
    }

@Suppress("ObjectPropertyName")
private var _Power: ImageVector? = null
