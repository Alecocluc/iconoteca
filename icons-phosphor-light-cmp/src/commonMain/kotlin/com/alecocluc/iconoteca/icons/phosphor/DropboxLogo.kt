package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DropboxLogo: ImageVector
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
                moveTo(235.42f, 151.07f)
                lineTo(190.54f, 120f)
                lineToRelative(44.88f, -31.07f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -9.86f)
                lineToRelative(-52f, -36f)
                arcToRelative(6f, 6f, 0f, false, false, -6.84f, 0f)
                lineTo(128f, 76.7f)
                lineTo(79.42f, 43.07f)
                arcToRelative(6f, 6f, 0f, false, false, -6.84f, 0f)
                lineToRelative(-52f, 36f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 9.86f)
                lineTo(65.46f, 120f)
                lineTo(20.58f, 151.07f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 9.86f)
                lineToRelative(52f, 36f)
                arcToRelative(6f, 6f, 0f, false, false, 6.84f, 0f)
                lineTo(128f, 163.3f)
                lineToRelative(48.58f, 33.63f)
                arcToRelative(6f, 6f, 0f, false, false, 6.84f, 0f)
                lineToRelative(52f, -36f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -9.86f)
                close()
                moveTo(128f, 148.7f)
                lineTo(86.54f, 120f)
                lineTo(128f, 91.3f)
                lineTo(169.46f, 120f)
                close()
                moveToRelative(52f, -93.4f)
                lineTo(221.46f, 84f)
                lineTo(180f, 112.7f)
                lineTo(138.54f, 84f)
                close()
                moveToRelative(-104f, 0f)
                lineTo(117.46f, 84f)
                lineTo(76f, 112.7f)
                lineTo(34.54f, 84f)
                close()
                moveToRelative(0f, 129.4f)
                lineTo(34.54f, 156f)
                lineTo(76f, 127.3f)
                lineTo(117.46f, 156f)
                close()
                moveToRelative(104f, 0f)
                lineTo(138.54f, 156f)
                lineTo(180f, 127.3f)
                lineTo(221.46f, 156f)
                close()
                moveTo(156.82f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -1.51f, 8.35f)
                lineToRelative(-23.89f, 16.54f)
                arcToRelative(6f, 6f, 0f, false, true, -6.84f, 0f)
                lineToRelative(-23.89f, -16.54f)
                arcToRelative(6f, 6f, 0f, false, true, 6.83f, -9.86f)
                lineTo(128f, 220.7f)
                lineToRelative(20.48f, -14.17f)
                arcTo(6f, 6f, 0f, false, true, 156.82f, 208f)
                close()
            }
        }.build()
        return _DropboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DropboxLogo: ImageVector? = null
