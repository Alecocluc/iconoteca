package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.UploadSimple: ImageVector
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
                moveTo(93.66f, 85.66f)
                lineTo(120f, 59.31f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(59.31f)
                lineToRelative(26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineToRelative(-40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-40f, 40f)
                arcTo(8f, 8f, 0f, false, false, 93.66f, 85.66f)
                close()
            }
        }.build()
        return _UploadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UploadSimple: ImageVector? = null
