package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DropboxLogo: ImageVector
    get() {
        if (_DropboxLogo != null) {
            return _DropboxLogo!!
        }
        _DropboxLogo = ImageVector.Builder(
            name = "DropboxLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.28f, 152.71f)
                lineTo(187f, 120f)
                lineToRelative(47.25f, -32.71f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.58f)
                lineToRelative(-52f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, -4.56f, 0f)
                lineTo(128f, 79.14f)
                lineTo(78.28f, 44.71f)
                arcToRelative(4f, 4f, 0f, false, false, -4.56f, 0f)
                lineToRelative(-52f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 6.58f)
                lineTo(69f, 120f)
                lineTo(21.72f, 152.71f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 6.58f)
                lineToRelative(52f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, 4.56f, 0f)
                lineTo(128f, 160.86f)
                lineToRelative(49.72f, 34.43f)
                arcToRelative(4f, 4f, 0f, false, false, 4.56f, 0f)
                lineToRelative(52f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.58f)
                close()
                moveTo(128f, 151.14f)
                lineTo(83f, 120f)
                lineToRelative(45f, -31.14f)
                lineTo(173f, 120f)
                close()
                moveToRelative(52f, -98.27f)
                lineTo(225f, 84f)
                lineToRelative(-45f, 31.13f)
                lineTo(135f, 84f)
                close()
                moveToRelative(-104f, 0f)
                lineTo(121f, 84f)
                lineTo(76f, 115.13f)
                lineTo(31f, 84f)
                close()
                moveToRelative(0f, 134.26f)
                lineTo(31f, 156f)
                lineToRelative(45f, -31.13f)
                lineTo(121f, 156f)
                close()
                moveToRelative(104f, 0f)
                lineTo(135f, 156f)
                lineToRelative(45f, -31.13f)
                lineTo(225f, 156f)
                close()
                moveToRelative(-24.82f, 22.05f)
                arcToRelative(4f, 4f, 0f, false, true, -1f, 5.57f)
                lineToRelative(-23.89f, 16.54f)
                arcToRelative(4f, 4f, 0f, false, true, -4.56f, 0f)
                lineToRelative(-23.89f, -16.54f)
                arcToRelative(4f, 4f, 0f, false, true, 4.56f, -6.58f)
                lineToRelative(21.61f, 15f)
                lineToRelative(21.61f, -15f)
                arcTo(4f, 4f, 0f, false, true, 155.18f, 209.18f)
                close()
            }
        }.build()
        return _DropboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DropboxLogo: ImageVector? = null
