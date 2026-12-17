package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandGrabbing: ImageVector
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
                moveTo(188f, 84f)
                arcToRelative(23.87f, 23.87f, 0f, false, false, -16.07f, 6.2f)
                arcTo(24f, 24f, 0f, false, false, 128f, 78.75f)
                arcTo(24f, 24f, 0f, false, false, 84f, 92f)
                verticalLineToRelative(24f)
                horizontalLineTo(68f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(12f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                verticalLineTo(108f)
                arcTo(24f, 24f, 0f, false, false, 188f, 84f)
                close()
                moveToRelative(16f, 68f)
                arcToRelative(76f, 76f, 0f, false, true, -152f, 0f)
                verticalLineTo(140f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(84f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(92f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(92f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(108f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
            }
        }.build()
        return _HandGrabbing!!
    }

@Suppress("ObjectPropertyName")
private var _HandGrabbing: ImageVector? = null
