package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Crosshair: ImageVector
    get() {
        if (_Crosshair != null) {
            return _Crosshair!!
        }
        _Crosshair = ImageVector.Builder(
            name = "Crosshair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 120f)
                horizontalLineToRelative(-8.34f)
                arcTo(96.14f, 96.14f, 0f, false, false, 136f, 32.34f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8.34f)
                arcTo(96.14f, 96.14f, 0f, false, false, 32.34f, 120f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8.34f)
                arcTo(96.14f, 96.14f, 0f, false, false, 120f, 223.66f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8.34f)
                arcTo(96.14f, 96.14f, 0f, false, false, 223.66f, 136f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-96f, 87.6f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(7.6f)
                arcTo(80.15f, 80.15f, 0f, false, true, 48.4f, 136f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48.4f)
                arcTo(80.15f, 80.15f, 0f, false, true, 120f, 48.4f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48.4f)
                arcTo(80.15f, 80.15f, 0f, false, true, 207.6f, 120f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(7.6f)
                arcTo(80.15f, 80.15f, 0f, false, true, 136f, 207.6f)
                close()
                moveTo(128f, 88f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 88f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 152f)
                close()
            }
        }.build()
        return _Crosshair!!
    }

@Suppress("ObjectPropertyName")
private var _Crosshair: ImageVector? = null
