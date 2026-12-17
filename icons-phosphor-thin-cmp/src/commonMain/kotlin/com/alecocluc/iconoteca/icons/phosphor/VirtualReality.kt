package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.VirtualReality: ImageVector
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
                moveTo(119.71f, 97.51f)
                lineToRelative(-26f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -7.42f, 0f)
                lineToRelative(-26f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, 7.42f, -3f)
                lineTo(90f, 149.37f)
                lineToRelative(22.29f, -54.88f)
                arcToRelative(4f, 4f, 0f, false, true, 7.42f, 3f)
                close()
                moveTo(252f, 128f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, 76f)
                horizontalLineTo(80f)
                arcTo(76f, 76f, 0f, false, true, 80f, 52f)
                horizontalLineToRelative(96f)
                arcTo(76.08f, 76.08f, 0f, false, true, 252f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, -68f, -68f)
                horizontalLineTo(80f)
                arcToRelative(68f, 68f, 0f, false, false, 0f, 136f)
                horizontalLineToRelative(96f)
                arcTo(68.07f, 68.07f, 0f, false, false, 244f, 128f)
                close()
                moveToRelative(-68.5f, 9.06f)
                lineToRelative(12f, 21f)
                arcToRelative(4f, 4f, 0f, false, true, -1.49f, 5.45f)
                arcToRelative(3.92f, 3.92f, 0f, false, true, -2f, 0.53f)
                arcToRelative(4f, 4f, 0f, false, true, -3.47f, -2f)
                lineTo(167.79f, 139.7f)
                arcToRelative(24.85f, 24.85f, 0f, false, true, -3.79f, 0.3f)
                horizontalLineTo(148f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(20f)
                arcToRelative(24f, 24f, 0f, false, true, 11.5f, 45.06f)
                close()
                moveTo(180f, 116f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(148f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(16f)
                arcTo(16f, 16f, 0f, false, false, 180f, 116f)
                close()
            }
        }.build()
        return _VirtualReality!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualReality: ImageVector? = null
