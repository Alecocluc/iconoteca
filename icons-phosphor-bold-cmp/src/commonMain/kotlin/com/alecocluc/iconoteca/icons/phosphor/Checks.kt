package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Checks: ImageVector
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
                moveTo(152.41f, 88.56f)
                lineToRelative(-89.6f, 88f)
                arcToRelative(12f, 12f, 0f, false, true, -16.82f, 0f)
                lineTo(7.59f, 138.85f)
                arcToRelative(12f, 12f, 0f, false, true, 16.82f, -17.13f)
                lineToRelative(30f, 29.46f)
                lineToRelative(81.19f, -79.74f)
                arcToRelative(12f, 12f, 0f, false, true, 16.82f, 17.12f)
                close()
                moveToRelative(96.15f, -17f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -0.15f)
                lineTo(150.4f, 151.18f)
                lineToRelative(-7.88f, -7.74f)
                arcToRelative(12f, 12f, 0f, false, false, -16.82f, 17.12f)
                lineToRelative(16.29f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 16.82f, 0f)
                lineToRelative(89.6f, -88f)
                arcTo(12f, 12f, 0f, false, false, 248.56f, 71.59f)
                close()
            }
        }.build()
        return _Checks!!
    }

@Suppress("ObjectPropertyName")
private var _Checks: ImageVector? = null
