package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UploadSimple: ImageVector
    get() {
        if (_UploadSimple != null) {
            return _UploadSimple!!
        }
        _UploadSimple = ImageVector.Builder(
            name = "UploadSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 80f)
                horizontalLineTo(88f)
                lineToRelative(40f, -40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(56f)
                horizontalLineTo(208f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(80.61f, 83.06f)
                arcToRelative(8f, 8f, 0f, false, true, 1.73f, -8.72f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(40f, 40f)
                arcTo(8f, 8f, 0f, false, true, 168f, 88f)
                horizontalLineTo(136f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                horizontalLineTo(88f)
                arcTo(8f, 8f, 0f, false, true, 80.61f, 83.06f)
                close()
                moveTo(107.31f, 72f)
                horizontalLineToRelative(41.38f)
                lineTo(128f, 51.31f)
                close()
            }
        }.build()
        return _UploadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UploadSimple: ImageVector? = null
