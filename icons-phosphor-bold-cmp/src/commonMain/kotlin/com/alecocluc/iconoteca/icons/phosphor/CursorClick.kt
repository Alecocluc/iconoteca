package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CursorClick: ImageVector
    get() {
        if (_CursorClick != null) {
            return _CursorClick!!
        }
        _CursorClick = ImageVector.Builder(
            name = "CursorClick",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(84f, 16f)
                verticalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(16f, 108f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(128.2f, 39.38f)
                arcToRelative(12f, 12f, 0f, false, false, 15.18f, -7.59f)
                lineToRelative(4f, -12f)
                arcToRelative(12f, 12f, 0f, false, false, -22.76f, -7.58f)
                lineToRelative(-4f, 12f)
                arcTo(12f, 12f, 0f, false, false, 128.2f, 39.38f)
                close()
                moveToRelative(-104f, 81.24f)
                lineToRelative(-12f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 7.58f, 22.76f)
                lineToRelative(12f, -4f)
                arcToRelative(12f, 12f, 0f, true, false, -7.58f, -22.76f)
                close()
                moveToRelative(197.93f, 60.55f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 28.29f)
                lineToRelative(-12.68f, 12.68f)
                arcToRelative(20f, 20f, 0f, false, true, -28.29f, 0f)
                lineToRelative(-45.51f, -45.51f)
                lineTo(118.54f, 216f)
                horizontalLineToRelative(0f)
                arcToRelative(19.81f, 19.81f, 0f, false, true, -18.27f, 12f)
                lineToRelative(-1f, 0f)
                arcToRelative(19.81f, 19.81f, 0f, false, true, -18f, -13.74f)
                lineTo(29f, 54.16f)
                arcTo(20f, 20f, 0f, false, true, 54.16f, 29f)
                lineTo(214.24f, 81.27f)
                arcTo(20f, 20f, 0f, false, true, 216f, 118.54f)
                lineToRelative(-39.37f, 17.12f)
                close()
                moveToRelative(-19.8f, 14.14f)
                lineTo(155.5f, 148.47f)
                arcTo(20f, 20f, 0f, false, true, 161.67f, 116f)
                lineToRelative(35f, -15.21f)
                lineTo(54.29f, 54.29f)
                lineToRelative(46.49f, 142.37f)
                lineToRelative(15.21f, -35f)
                arcTo(20f, 20f, 0f, false, true, 130.6f, 150f)
                arcToRelative(19.74f, 19.74f, 0f, false, true, 3.74f, -0.36f)
                arcToRelative(20f, 20f, 0f, false, true, 14.13f, 5.86f)
                lineToRelative(46.84f, 46.84f)
                close()
            }
        }.build()
        return _CursorClick!!
    }

@Suppress("ObjectPropertyName")
private var _CursorClick: ImageVector? = null
