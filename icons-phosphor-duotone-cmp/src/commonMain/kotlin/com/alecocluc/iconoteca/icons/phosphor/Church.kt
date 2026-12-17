package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Church: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 152f)
                verticalLineToRelative(64f)
                horizontalLineTo(184f)
                verticalLineTo(128f)
                close()
                moveTo(32f, 216f)
                horizontalLineTo(72f)
                verticalLineTo(128f)
                lineTo(32f, 152f)
                close()
            }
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
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 228.12f, 145.14f)
                close()
                moveTo(40f, 156.53f)
                lineToRelative(24f, -14.4f)
                verticalLineTo(208f)
                horizontalLineTo(40f)
                close()
                moveTo(128f, 144f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(40f)
                horizontalLineTo(80f)
                verticalLineTo(108.64f)
                lineToRelative(48f, -27.43f)
                lineToRelative(48f, 27.43f)
                verticalLineTo(208f)
                horizontalLineTo(152f)
                verticalLineTo(168f)
                arcTo(24f, 24f, 0f, false, false, 128f, 144f)
                close()
                moveToRelative(88f, 64f)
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
