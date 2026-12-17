package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UploadSimple: ImageVector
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
                moveTo(222f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(92.24f, 84.24f)
                lineTo(122f, 54.49f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(54.49f)
                lineToRelative(29.76f, 29.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineToRelative(-40f, -40f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _UploadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UploadSimple: ImageVector? = null
