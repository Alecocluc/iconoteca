package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Link: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(209.94f, 113.94f)
                lineToRelative(-28f, 28f)
                arcToRelative(47.76f, 47.76f, 0f, false, true, -26.52f, 13.48f)
                arcToRelative(47.76f, 47.76f, 0f, false, true, -13.48f, 26.52f)
                lineToRelative(-28f, 28f)
                arcToRelative(48f, 48f, 0f, false, true, -67.88f, -67.88f)
                lineToRelative(28f, -28f)
                arcToRelative(47.76f, 47.76f, 0f, false, true, 26.52f, -13.48f)
                arcToRelative(47.76f, 47.76f, 0f, false, true, 13.48f, -26.52f)
                lineToRelative(28f, -28f)
                arcToRelative(48f, 48f, 0f, false, true, 67.88f, 67.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137.54f, 186.36f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.31f)
                lineToRelative(-17.94f, 18f)
                arcTo(56f, 56f, 0f, false, true, 40.38f, 136.4f)
                lineTo(68.5f, 108.29f)
                arcTo(56f, 56f, 0f, false, true, 145.31f, 106f)
                arcToRelative(8f, 8f, 0f, true, true, -10.64f, 12f)
                arcToRelative(40f, 40f, 0f, false, false, -54.85f, 1.63f)
                lineTo(51.7f, 147.72f)
                arcToRelative(40f, 40f, 0f, true, false, 56.58f, 56.58f)
                lineToRelative(17.94f, -17.94f)
                arcTo(8f, 8f, 0f, false, true, 137.54f, 186.36f)
                close()
                moveToRelative(78.08f, -146f)
                arcToRelative(56.08f, 56.08f, 0f, false, false, -79.22f, 0f)
                lineTo(118.46f, 58.33f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.31f)
                lineTo(147.72f, 51.7f)
                arcToRelative(40f, 40f, 0f, false, true, 56.58f, 56.58f)
                lineTo(176.18f, 136.4f)
                arcTo(40f, 40f, 0f, false, true, 121.33f, 138f)
                arcTo(8f, 8f, 0f, true, false, 110.69f, 150f)
                arcToRelative(56f, 56f, 0f, false, false, 76.81f, -2.27f)
                lineToRelative(28.12f, -28.11f)
                arcTo(56.08f, 56.08f, 0f, false, false, 215.62f, 40.38f)
                close()
            }
        }.build()
        return _Link!!
    }

@Suppress("ObjectPropertyName")
private var _Link: ImageVector? = null
