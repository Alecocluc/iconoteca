package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UploadSimple: ImageVector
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
                moveTo(228f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(52f)
                horizontalLineTo(204f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(96.49f, 88.49f)
                lineTo(116f, 69f)
                verticalLineToRelative(83f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(69f)
                lineToRelative(19.51f, 19.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineToRelative(-40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                close()
            }
        }.build()
        return _UploadSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UploadSimple: ImageVector? = null
