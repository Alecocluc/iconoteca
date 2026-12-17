package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Checks: ImageVector
    get() {
        if (_Checks != null) {
            return _Checks!!
        }
        _Checks = ImageVector.Builder(
            name = "Checks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(149.61f, 85.71f)
                lineToRelative(-89.6f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -11.22f, 0f)
                lineTo(10.39f, 136f)
                arcToRelative(8f, 8f, 0f, true, true, 11.22f, -11.41f)
                lineTo(54.4f, 156.79f)
                lineToRelative(84f, -82.5f)
                arcToRelative(8f, 8f, 0f, true, true, 11.22f, 11.42f)
                close()
                moveToRelative(96.1f, -11.32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -0.1f)
                lineToRelative(-84f, 82.5f)
                lineToRelative(-18.83f, -18.5f)
                arcToRelative(8f, 8f, 0f, false, false, -11.21f, 11.42f)
                lineToRelative(24.43f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 11.22f, 0f)
                lineToRelative(89.6f, -88f)
                arcTo(8f, 8f, 0f, false, false, 245.71f, 74.39f)
                close()
            }
        }.build()
        return _Checks!!
    }

@Suppress("ObjectPropertyName")
private var _Checks: ImageVector? = null
