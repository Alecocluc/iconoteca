package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandGrabbing: ImageVector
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
            ) {
                moveTo(188f, 76f)
                arcToRelative(31.85f, 31.85f, 0f, false, false, -11.21f, 2f)
                arcToRelative(32f, 32f, 0f, false, false, -48.79f, -11f)
                arcTo(32f, 32f, 0f, false, false, 76f, 92f)
                verticalLineToRelative(16f)
                horizontalLineTo(68f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                verticalLineToRelative(12f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                verticalLineTo(108f)
                arcTo(32f, 32f, 0f, false, false, 188f, 76f)
                close()
                moveToRelative(8f, 76f)
                arcToRelative(68f, 68f, 0f, false, true, -136f, 0f)
                verticalLineTo(140f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(92f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(92f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(108f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _HandGrabbing!!
    }

@Suppress("ObjectPropertyName")
private var _HandGrabbing: ImageVector? = null
