package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlenearby: ImageVector
    get() {
        if (_Googlenearby != null) {
            return _Googlenearby!!
        }
        _Googlenearby = ImageVector.Builder(
            name = "Googlenearby",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5459f, 12.0003f)
                lineTo(12.001f, 6.545f)
                lineToRelative(5.4541f, 5.4552f)
                lineToRelative(-5.4541f, 5.454f)
                close()
                moveToRelative(16.9763f, -1.154f)
                lineTo(13.158f, 0.48f)
                arcToRelative(1.635f, 1.635f, 0f, false, false, -2.314f, 0f)
                lineTo(0.4778f, 10.8462f)
                arcToRelative(1.629f, 1.629f, 0f, false, false, 0f, 2.305f)
                lineTo(10.848f, 23.5226f)
                arcToRelative(1.629f, 1.629f, 0f, false, false, 2.304f, 0f)
                lineToRelative(10.3702f, -10.3712f)
                arcToRelative(1.629f, 1.629f, 0f, false, false, 0f, -2.305f)
                close()
                moveTo(12f, 20.7263f)
                lineToRelative(-8.7272f, -8.7281f)
                lineTo(12f, 3.27f)
                lineToRelative(8.7272f, 8.7282f)
                close()
            }
        }.build()
        return _Googlenearby!!
    }

@Suppress("ObjectPropertyName")
private var _Googlenearby: ImageVector? = null
