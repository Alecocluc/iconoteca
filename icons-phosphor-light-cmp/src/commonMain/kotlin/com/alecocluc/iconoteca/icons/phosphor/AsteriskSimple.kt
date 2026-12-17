package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AsteriskSimple: ImageVector
    get() {
        if (_AsteriskSimple != null) {
            return _AsteriskSimple!!
        }
        _AsteriskSimple = ImageVector.Builder(
            name = "AsteriskSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.23f, 101.57f)
                lineToRelative(-72.6f, 29f)
                lineToRelative(51.11f, 65.71f)
                arcToRelative(6f, 6f, 0f, false, true, -9.48f, 7.36f)
                lineTo(128f, 137.77f)
                lineTo(76.74f, 203.68f)
                arcToRelative(6f, 6f, 0f, true, true, -9.48f, -7.36f)
                lineToRelative(51.11f, -65.71f)
                lineToRelative(-72.6f, -29f)
                arcToRelative(6f, 6f, 0f, true, true, 4.46f, -11.14f)
                lineTo(122f, 119.14f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(79.14f)
                lineToRelative(71.77f, -28.71f)
                arcToRelative(6f, 6f, 0f, true, true, 4.46f, 11.14f)
                close()
            }
        }.build()
        return _AsteriskSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AsteriskSimple: ImageVector? = null
