package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Headset: ImageVector
    get() {
        if (_Headset != null) {
            return _Headset!!
        }
        _Headset = ImageVector.Builder(
            name = "Headset",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(199.05f, 57.48f)
                arcTo(100.07f, 100.07f, 0f, false, false, 28f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(144f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(36.08f)
                arcTo(92f, 92f, 0f, false, true, 128f, 36f)
                horizontalLineToRelative(0.7f)
                arcToRelative(91.75f, 91.75f, 0f, false, true, 91.22f, 88f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(56f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(128f)
                arcTo(99.44f, 99.44f, 0f, false, false, 199.05f, 57.48f)
                close()
                moveTo(64f, 132f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(132f)
                close()
                moveToRelative(116f, 52f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(64f)
                horizontalLineTo(192f)
                arcTo(12f, 12f, 0f, false, true, 180f, 184f)
                close()
            }
        }.build()
        return _Headset!!
    }

@Suppress("ObjectPropertyName")
private var _Headset: ImageVector? = null
