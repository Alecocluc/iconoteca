package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.12f, 145.14f)
                lineTo(192f, 123.47f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -4f, -7f)
                lineTo(136f, 67.36f)
                verticalLineTo(48f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(32f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(16f)
                verticalLineTo(67.36f)
                lineTo(68f, 97.05f)
                arcToRelative(8f, 8f, 0f, false, false, -4f, 7f)
                verticalLineToRelative(19.47f)
                lineTo(27.88f, 145.14f)
                arcTo(8f, 8f, 0f, false, false, 24f, 152f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 228.12f, 145.14f)
                close()
                moveTo(64f, 208f)
                horizontalLineTo(40f)
                verticalLineTo(156.53f)
                lineToRelative(24f, -14.4f)
                close()
                moveToRelative(152f, 0f)
                horizontalLineTo(192f)
                verticalLineTo(142.13f)
                lineToRelative(24f, 14.4f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
