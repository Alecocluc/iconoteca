package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DropboxLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 84f)
                lineTo(76f, 120f)
                lineTo(24f, 84f)
                lineTo(76f, 48f)
                close()
                moveToRelative(104f, 0f)
                lineTo(180f, 48f)
                lineTo(128f, 84f)
                lineToRelative(52f, 36f)
                close()
                moveTo(24f, 156f)
                lineToRelative(52f, 36f)
                lineToRelative(52f, -36f)
                lineTo(76f, 120f)
                close()
                moveToRelative(104f, 0f)
                lineToRelative(52f, 36f)
                lineToRelative(52f, -36f)
                lineToRelative(-52f, -36f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236.55f, 149.42f)
                lineTo(194.05f, 120f)
                lineToRelative(42.5f, -29.42f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.16f)
                lineToRelative(-52f, -36f)
                arcToRelative(8f, 8f, 0f, false, false, -9.1f, 0f)
                lineTo(128f, 74.27f)
                lineTo(80.55f, 41.42f)
                arcToRelative(8f, 8f, 0f, false, false, -9.1f, 0f)
                lineToRelative(-52f, 36f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 13.16f)
                lineTo(62f, 120f)
                lineToRelative(-42.5f, 29.42f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 13.16f)
                lineToRelative(52f, 36f)
                arcToRelative(8f, 8f, 0f, false, false, 9.1f, 0f)
                lineTo(128f, 165.73f)
                lineToRelative(47.45f, 32.85f)
                arcToRelative(8f, 8f, 0f, false, false, 9.1f, 0f)
                lineToRelative(52f, -36f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.16f)
                close()
                moveTo(180f, 57.73f)
                lineTo(218f, 84f)
                lineTo(180f, 110.27f)
                lineTo(142.05f, 84f)
                close()
                moveTo(38.05f, 84f)
                lineTo(76f, 57.73f)
                lineTo(114f, 84f)
                lineTo(76f, 110.27f)
                close()
                moveToRelative(38f, 98.27f)
                lineTo(38.05f, 156f)
                lineToRelative(38f, -26.27f)
                lineTo(114f, 156f)
                close()
                moveToRelative(14f, -62.27f)
                lineToRelative(38f, -26.27f)
                lineTo(166f, 120f)
                lineTo(128f, 146.27f)
                close()
                moveToRelative(90f, 62.27f)
                lineTo(142.05f, 156f)
                lineTo(180f, 129.73f)
                lineTo(218f, 156f)
                close()
                moveToRelative(-21.53f, 24.64f)
                arcToRelative(8f, 8f, 0f, false, true, -2f, 11.13f)
                lineToRelative(-23.89f, 16.54f)
                arcToRelative(8f, 8f, 0f, false, true, -9.1f, 0f)
                lineTo(99.56f, 218f)
                arcToRelative(8f, 8f, 0f, false, true, 9.1f, -13.16f)
                lineTo(128f, 218.27f)
                lineToRelative(19.34f, -13.39f)
                arcTo(8f, 8f, 0f, false, true, 158.47f, 206.91f)
                close()
            }
        }.build()
        return _DropboxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DropboxLogo: ImageVector? = null
