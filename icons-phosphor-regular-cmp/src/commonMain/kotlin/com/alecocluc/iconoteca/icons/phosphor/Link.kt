package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Link: ImageVector
    get() {
        if (_Link != null) {
            return _Link!!
        }
        _Link = ImageVector.Builder(
            name = "Link",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137.54f, 186.36f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.31f)
                lineToRelative(-9.94f, 10f)
                arcTo(56f, 56f, 0f, false, true, 48.38f, 128.4f)
                lineTo(72.5f, 104.28f)
                arcTo(56f, 56f, 0f, false, true, 149.31f, 102f)
                arcToRelative(8f, 8f, 0f, true, true, -10.64f, 12f)
                arcToRelative(40f, 40f, 0f, false, false, -54.85f, 1.63f)
                lineTo(59.7f, 139.72f)
                arcToRelative(40f, 40f, 0f, false, false, 56.58f, 56.58f)
                lineToRelative(9.94f, -9.94f)
                arcTo(8f, 8f, 0f, false, true, 137.54f, 186.36f)
                close()
                moveToRelative(70.08f, -138f)
                arcToRelative(56.08f, 56.08f, 0f, false, false, -79.22f, 0f)
                lineToRelative(-9.94f, 9.95f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.31f)
                lineToRelative(9.94f, -9.94f)
                arcToRelative(40f, 40f, 0f, false, true, 56.58f, 56.58f)
                lineTo(172.18f, 140.4f)
                arcTo(40f, 40f, 0f, false, true, 117.33f, 142f)
                arcTo(8f, 8f, 0f, true, false, 106.69f, 154f)
                arcToRelative(56f, 56f, 0f, false, false, 76.81f, -2.26f)
                lineToRelative(24.12f, -24.12f)
                arcTo(56.08f, 56.08f, 0f, false, false, 207.62f, 48.38f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
