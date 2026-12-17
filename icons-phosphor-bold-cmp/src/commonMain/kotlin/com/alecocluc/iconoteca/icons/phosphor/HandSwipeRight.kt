package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandSwipeRight: ImageVector
    get() {
        if (_HandSwipeRight != null) {
            return _HandSwipeRight!!
        }
        _HandSwipeRight = ImageVector.Builder(
            name = "HandSwipeRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 148f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 13.85f, -1.63f, 26.52f, -4.58f, 35.68f)
                arcToRelative(12f, 12f, 0f, true, true, -22.84f, -7.36f)
                curveToRelative(2.14f, -6.65f, 3.42f, -17.24f, 3.42f, -28.32f)
                verticalLineTo(148f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(132f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, -22.18f, 6.34f)
                lineToRelative(-18.68f, -30f)
                lineToRelative(-0.21f, -0.34f)
                arcTo(8f, 8f, 0f, false, false, 37f, 167.92f)
                lineTo(62.27f, 209.8f)
                arcToRelative(12f, 12f, 0f, false, true, -20.56f, 12.39f)
                lineToRelative(-25.31f, -42f)
                lineToRelative(-0.12f, -0.2f)
                arcTo(32f, 32f, 0f, false, true, 68f, 142.83f)
                verticalLineTo(76f)
                arcToRelative(32f, 32f, 0f, false, true, 64f, 0f)
                verticalLineToRelative(25f)
                arcToRelative(32f, 32f, 0f, false, true, 36.78f, 17f)
                arcTo(32f, 32f, 0f, false, true, 212f, 148f)
                close()
                moveTo(248.48f, 47.51f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(211f, 44f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(43f)
                lineTo(199.51f, 79.51f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                lineToRelative(32f, -32f)
                arcTo(12f, 12f, 0f, false, false, 248.48f, 47.51f)
                close()
            }
        }.build()
        return _HandSwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _HandSwipeRight: ImageVector? = null
