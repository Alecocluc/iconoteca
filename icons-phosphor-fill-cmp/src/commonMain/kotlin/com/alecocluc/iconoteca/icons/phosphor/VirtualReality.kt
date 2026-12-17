package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.VirtualReality: ImageVector
    get() {
        if (_VirtualReality != null) {
            return _VirtualReality!!
        }
        _VirtualReality = ImageVector.Builder(
            name = "VirtualReality",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 116f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(152f)
                verticalLineTo(104f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 116f)
                close()
                moveToRelative(80f, 12f)
                arcToRelative(80.09f, 80.09f, 0f, false, true, -80f, 80f)
                horizontalLineTo(80f)
                arcTo(80f, 80f, 0f, false, true, 80f, 48f)
                horizontalLineToRelative(96f)
                arcTo(80.09f, 80.09f, 0f, false, true, 256f, 128f)
                close()
                moveTo(119f, 88.59f)
                arcTo(8f, 8f, 0f, false, false, 108.59f, 93f)
                lineTo(90f, 138.74f)
                lineTo(71.41f, 93f)
                arcToRelative(8f, 8f, 0f, true, false, -14.82f, 6f)
                lineToRelative(26f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, 14.82f, 0f)
                lineToRelative(26f, -64f)
                arcTo(8f, 8f, 0f, false, false, 119f, 88.59f)
                close()
                moveToRelative(61.83f, 49.76f)
                arcTo(28f, 28f, 0f, false, false, 164f, 88f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(12f)
                curveToRelative(0.54f, 0f, 1.08f, 0f, 1.61f, -0.05f)
                lineToRelative(11.44f, 20f)
                arcTo(8f, 8f, 0f, false, false, 191f, 156f)
                close()
            }
        }.build()
        return _VirtualReality!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualReality: ImageVector? = null
