package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Hash: ImageVector
    get() {
        if (_Hash != null) {
            return _Hash!!
        }
        _Hash = ImageVector.Builder(
            name = "Hash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 90f)
                horizontalLineTo(173f)
                lineToRelative(8.89f, -48.93f)
                arcToRelative(6f, 6f, 0f, true, false, -11.8f, -2.14f)
                lineTo(160.81f, 90f)
                horizontalLineTo(109f)
                lineToRelative(8.89f, -48.93f)
                arcToRelative(6f, 6f, 0f, false, false, -11.8f, -2.14f)
                lineTo(96.81f, 90f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(94.63f)
                lineToRelative(-9.46f, 52f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(83f)
                lineTo(74.1f, 214.93f)
                arcToRelative(6f, 6f, 0f, false, false, 4.83f, 7f)
                arcTo(5.64f, 5.64f, 0f, false, false, 80f, 222f)
                arcToRelative(6f, 6f, 0f, false, false, 5.89f, -4.93f)
                lineTo(95.19f, 166f)
                horizontalLineTo(147f)
                lineToRelative(-8.89f, 48.93f)
                arcToRelative(6f, 6f, 0f, false, false, 4.83f, 7f)
                arcToRelative(5.64f, 5.64f, 0f, false, false, 1.08f, 0.1f)
                arcToRelative(6f, 6f, 0f, false, false, 5.89f, -4.93f)
                lineTo(159.19f, 166f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(161.37f)
                lineToRelative(9.46f, -52f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-74.83f, 64f)
                horizontalLineTo(97.37f)
                lineToRelative(9.46f, -52f)
                horizontalLineToRelative(51.8f)
                close()
            }
        }.build()
        return _Hash!!
    }

@Suppress("ObjectPropertyName")
private var _Hash: ImageVector? = null
