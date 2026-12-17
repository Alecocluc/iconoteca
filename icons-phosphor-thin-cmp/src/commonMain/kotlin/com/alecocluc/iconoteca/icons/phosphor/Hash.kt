package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Hash: ImageVector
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
                moveTo(224f, 92f)
                horizontalLineTo(170.61f)
                lineToRelative(9.33f, -51.28f)
                arcToRelative(4f, 4f, 0f, true, false, -7.88f, -1.44f)
                lineTo(162.48f, 92f)
                horizontalLineTo(106.61f)
                lineToRelative(9.33f, -51.28f)
                arcToRelative(4f, 4f, 0f, true, false, -7.88f, -1.44f)
                lineTo(98.48f, 92f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(97f)
                lineTo(86.84f, 156f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(85.39f)
                lineToRelative(-9.33f, 51.28f)
                arcToRelative(4f, 4f, 0f, false, false, 3.22f, 4.65f)
                arcTo(3.65f, 3.65f, 0f, false, false, 80f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 3.94f, -3.29f)
                lineTo(93.52f, 164f)
                horizontalLineToRelative(55.87f)
                lineToRelative(-9.33f, 51.28f)
                arcToRelative(4f, 4f, 0f, false, false, 3.22f, 4.65f)
                arcToRelative(3.65f, 3.65f, 0f, false, false, 0.72f, 0.07f)
                arcToRelative(4f, 4f, 0f, false, false, 3.94f, -3.29f)
                lineTo(157.52f, 164f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(159f)
                lineToRelative(10.19f, -56f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-73.16f, 64f)
                horizontalLineTo(95f)
                lineToRelative(10.19f, -56f)
                horizontalLineTo(161f)
                close()
            }
        }.build()
        return _Hash!!
    }

@Suppress("ObjectPropertyName")
private var _Hash: ImageVector? = null
