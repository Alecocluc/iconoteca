package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UploadSimple: ImageVector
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
                moveTo(220f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(90.83f, 82.83f)
                lineTo(124f, 49.66f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(49.66f)
                lineToRelative(33.17f, 33.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineToRelative(-40f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _UploadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UploadSimple: ImageVector? = null
