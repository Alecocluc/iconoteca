package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sun: ImageVector
    get() {
        if (_Sun != null) {
            return _Sun!!
        }
        _Sun = ImageVector.Builder(
            name = "Sun",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 40f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(68f, 88f)
                arcToRelative(62f, 62f, 0f, true, true, -62f, -62f)
                arcTo(62.07f, 62.07f, 0f, false, true, 190f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(50f, 50f, 0f, true, false, -50f, 50f)
                arcTo(50.06f, 50.06f, 0f, false, false, 178f, 128f)
                close()
                moveTo(59.76f, 68.24f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, -8.48f)
                lineToRelative(-16f, -16f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
                moveToRelative(0f, 119.52f)
                lineToRelative(-16f, 16f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(16f, -16f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, -8.48f)
                close()
                moveTo(192f, 70f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -1.76f)
                lineToRelative(16f, -16f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-16f, 16f)
                arcTo(6f, 6f, 0f, false, false, 192f, 70f)
                close()
                moveToRelative(4.24f, 117.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(16f, 16f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(46f, 128f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 46f, 128f)
                close()
                moveToRelative(82f, 82f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(216f)
                arcTo(6f, 6f, 0f, false, false, 128f, 210f)
                close()
                moveToRelative(112f, -88f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _Sun!!
    }

@Suppress("ObjectPropertyName")
private var _Sun: ImageVector? = null
