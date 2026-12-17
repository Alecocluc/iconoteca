package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DropboxLogo: ImageVector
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
                moveTo(238.83f, 146.13f)
                lineTo(201.08f, 120f)
                lineToRelative(37.75f, -26.13f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -19.74f)
                lineToRelative(-52f, -36f)
                arcToRelative(12f, 12f, 0f, false, false, -13.66f, 0f)
                lineTo(128f, 69.41f)
                lineTo(82.83f, 38.13f)
                arcToRelative(12f, 12f, 0f, false, false, -13.66f, 0f)
                lineToRelative(-52f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 19.74f)
                lineTo(54.92f, 120f)
                lineTo(17.17f, 146.13f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 19.74f)
                lineToRelative(52f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 13.66f, 0f)
                lineTo(128f, 170.59f)
                lineToRelative(45.17f, 31.28f)
                arcToRelative(12f, 12f, 0f, false, false, 13.66f, 0f)
                lineToRelative(52f, -36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -19.74f)
                close()
                moveTo(128f, 141.41f)
                lineTo(97.08f, 120f)
                lineTo(128f, 98.59f)
                lineTo(158.92f, 120f)
                close()
                moveTo(180f, 62.6f)
                lineTo(210.92f, 84f)
                lineTo(180f, 105.4f)
                lineTo(149.08f, 84f)
                close()
                moveToRelative(-104f, 0f)
                lineTo(106.92f, 84f)
                lineTo(76f, 105.4f)
                lineTo(45.08f, 84f)
                close()
                moveToRelative(0f, 114.8f)
                lineTo(45.08f, 156f)
                lineTo(76f, 134.6f)
                lineTo(106.92f, 156f)
                close()
                moveToRelative(104f, 0f)
                lineTo(149.08f, 156f)
                lineTo(180f, 134.6f)
                lineTo(210.92f, 156f)
                close()
                moveToRelative(-25.27f, 32.09f)
                arcToRelative(12f, 12f, 0f, false, true, -3f, 16.7f)
                lineToRelative(-16.86f, 11.68f)
                arcToRelative(12f, 12f, 0f, false, true, -13.66f, 0f)
                lineToRelative(-16.86f, -11.68f)
                arcTo(12f, 12f, 0f, true, true, 118f, 206.46f)
                lineToRelative(10f, 6.94f)
                lineToRelative(10f, -6.94f)
                arcTo(12f, 12f, 0f, false, true, 154.73f, 209.49f)
                close()
            }
        }.build()
        return _DropboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DropboxLogo: ImageVector? = null
