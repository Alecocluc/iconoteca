package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AsteriskSimple: ImageVector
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
                moveTo(209.48f, 99.71f)
                lineToRelative(-75.06f, 30f)
                lineToRelative(52.74f, 67.8f)
                arcToRelative(4f, 4f, 0f, false, true, -0.71f, 5.62f)
                arcTo(3.93f, 3.93f, 0f, false, true, 184f, 204f)
                arcToRelative(4f, 4f, 0f, false, true, -3.16f, -1.54f)
                lineTo(128f, 134.52f)
                lineTo(75.16f, 202.46f)
                arcTo(4f, 4f, 0f, false, true, 72f, 204f)
                arcToRelative(4f, 4f, 0f, false, true, -2.45f, -0.84f)
                arcToRelative(4f, 4f, 0f, false, true, -0.71f, -5.62f)
                lineToRelative(52.74f, -67.8f)
                lineToRelative(-75.06f, -30f)
                arcToRelative(4f, 4f, 0f, true, true, 3f, -7.42f)
                lineTo(124f, 122.09f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(82.09f)
                lineToRelative(74.51f, -29.8f)
                arcToRelative(4f, 4f, 0f, true, true, 3f, 7.42f)
                close()
            }
        }.build()
        return _AsteriskSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AsteriskSimple: ImageVector? = null
