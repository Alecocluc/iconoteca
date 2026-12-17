package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.EjectSimple: ImageVector
    get() {
        if (_EjectSimple != null) {
            return _EjectSimple!!
        }
        _EjectSimple = ImageVector.Builder(
            name = "EjectSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 208f)
                close()
                moveTo(22f, 160.57f)
                arcToRelative(20f, 20f, 0f, false, true, 2.52f, -21.32f)
                lineTo(106.16f, 38.43f)
                arcToRelative(28.08f, 28.08f, 0f, false, true, 43.68f, 0f)
                lineToRelative(81.65f, 100.82f)
                arcTo(20.1f, 20.1f, 0f, false, true, 215.91f, 172f)
                horizontalLineTo(40.09f)
                arcTo(19.9f, 19.9f, 0f, false, true, 22f, 160.57f)
                close()
                moveTo(48.3f, 148f)
                horizontalLineTo(207.7f)
                lineTo(131.2f, 53.53f)
                arcToRelative(4.11f, 4.11f, 0f, false, false, -6.4f, 0f)
                close()
            }
        }.build()
        return _EjectSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EjectSimple: ImageVector? = null
