package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandGrabbing: ImageVector
    get() {
        if (_HandGrabbing != null) {
            return _HandGrabbing!!
        }
        _HandGrabbing = ImageVector.Builder(
            name = "HandGrabbing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 108f)
                verticalLineToRelative(44f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                verticalLineTo(140f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, -20f)
                horizontalLineTo(88f)
                verticalLineTo(92f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 80f)
                arcToRelative(27.79f, 27.79f, 0f, false, false, -13.36f, 3.4f)
                arcToRelative(28f, 28f, 0f, false, false, -46.64f, -11f)
                arcTo(28f, 28f, 0f, false, false, 80f, 92f)
                verticalLineToRelative(20f)
                horizontalLineTo(68f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(12f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                verticalLineTo(108f)
                arcTo(28f, 28f, 0f, false, false, 188f, 80f)
                close()
                moveToRelative(12f, 72f)
                arcToRelative(72f, 72f, 0f, false, true, -144f, 0f)
                verticalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(108f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _HandGrabbing!!
    }

@Suppress("ObjectPropertyName")
private var _HandGrabbing: ImageVector? = null
