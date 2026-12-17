package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AsteriskSimple: ImageVector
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
                moveTo(212.45f, 107.14f)
                lineToRelative(-65.19f, 26.08f)
                lineToRelative(46.21f, 59.41f)
                arcToRelative(12f, 12f, 0f, true, true, -18.94f, 14.74f)
                lineTo(128f, 147.55f)
                lineTo(81.47f, 207.37f)
                arcToRelative(12f, 12f, 0f, false, true, -18.94f, -14.74f)
                lineToRelative(46.21f, -59.41f)
                lineTo(43.55f, 107.14f)
                arcToRelative(12f, 12f, 0f, true, true, 8.91f, -22.28f)
                lineTo(116f, 110.28f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(70.28f)
                lineToRelative(63.54f, -25.42f)
                arcToRelative(12f, 12f, 0f, true, true, 8.91f, 22.28f)
                close()
            }
        }.build()
        return _AsteriskSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AsteriskSimple: ImageVector? = null
