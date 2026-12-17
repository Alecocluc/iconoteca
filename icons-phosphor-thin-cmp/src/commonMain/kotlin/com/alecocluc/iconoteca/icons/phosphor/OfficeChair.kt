package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.OfficeChair: ImageVector
    get() {
        if (_OfficeChair != null) {
            return _OfficeChair!!
        }
        _OfficeChair = ImageVector.Builder(
            name = "OfficeChair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(219.82f)
                arcTo(44.06f, 44.06f, 0f, false, true, 176f, 172f)
                horizontalLineTo(132f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(28f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(132f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(212f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                horizontalLineToRelative(28f)
                verticalLineTo(172f)
                horizontalLineTo(80f)
                arcToRelative(44.06f, 44.06f, 0f, false, true, -43.82f, -40f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(96f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(24f)
                arcTo(4f, 4f, 0f, false, true, 244f, 128f)
                close()
                moveTo(70.94f, 135.86f)
                arcToRelative(12f, 12f, 0f, false, true, -2.82f, -9.56f)
                lineToRelative(13.72f, -96f)
                arcTo(12.06f, 12.06f, 0f, false, true, 93.72f, 20f)
                horizontalLineToRelative(68.56f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 11.88f, 10.3f)
                lineToRelative(13.72f, 96f)
                arcTo(12f, 12f, 0f, false, true, 176f, 140f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 70.94f, 135.86f)
                close()
                moveToRelative(6f, -5.24f)
                arcTo(3.93f, 3.93f, 0f, false, false, 80f, 132f)
                horizontalLineToRelative(96f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 3f, -1.38f)
                arcToRelative(4f, 4f, 0f, false, false, 0.94f, -3.19f)
                lineToRelative(-13.72f, -96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -3.43f)
                horizontalLineTo(93.72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 3.43f)
                lineTo(76f, 127.43f)
                arcTo(4f, 4f, 0f, false, false, 77f, 130.62f)
                close()
            }
        }.build()
        return _OfficeChair!!
    }

@Suppress("ObjectPropertyName")
private var _OfficeChair: ImageVector? = null
