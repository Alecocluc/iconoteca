package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.VirtualReality: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 128f)
                horizontalLineToRelative(0f)
                arcToRelative(72f, 72f, 0f, false, true, -72f, 72f)
                horizontalLineTo(80f)
                arcTo(72f, 72f, 0f, false, true, 8f, 128f)
                horizontalLineTo(8f)
                arcTo(72f, 72f, 0f, false, true, 80f, 56f)
                horizontalLineToRelative(96f)
                arcTo(72f, 72f, 0f, false, true, 248f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(123.41f, 99f)
                lineToRelative(-26f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -14.82f, 0f)
                lineToRelative(-26f, -64f)
                arcToRelative(8f, 8f, 0f, true, true, 14.82f, -6f)
                lineTo(90f, 138.74f)
                lineTo(108.59f, 93f)
                arcToRelative(8f, 8f, 0f, true, true, 14.82f, 6f)
                close()
                moveTo(256f, 128f)
                arcToRelative(80.09f, 80.09f, 0f, false, true, -80f, 80f)
                horizontalLineTo(80f)
                arcTo(80f, 80f, 0f, false, true, 80f, 48f)
                horizontalLineToRelative(96f)
                arcTo(80.09f, 80.09f, 0f, false, true, 256f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, -64f, -64f)
                horizontalLineTo(80f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, 128f)
                horizontalLineToRelative(96f)
                arcTo(64.07f, 64.07f, 0f, false, false, 240f, 128f)
                close()
                moveToRelative(-59.16f, 10.35f)
                lineTo(191f, 156f)
                arcToRelative(8f, 8f, 0f, false, true, -13.9f, 7.94f)
                lineToRelative(-11.44f, -20f)
                curveToRelative(-0.53f, 0f, -1.07f, 0.05f, -1.61f, 0.05f)
                horizontalLineTo(152f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(20f)
                arcToRelative(28f, 28f, 0f, false, true, 16.84f, 50.35f)
                close()
                moveTo(152f, 128f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(152f)
                close()
            }
        }.build()
        return _VirtualReality!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualReality: ImageVector? = null
