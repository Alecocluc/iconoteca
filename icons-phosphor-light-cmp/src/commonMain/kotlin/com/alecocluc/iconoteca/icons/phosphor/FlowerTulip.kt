package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FlowerTulip: ImageVector
    get() {
        if (_FlowerTulip != null) {
            return _FlowerTulip!!
        }
        _FlowerTulip = ImageVector.Builder(
            name = "FlowerTulip",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 50f)
                arcToRelative(85.52f, 85.52f, 0f, false, false, -36.17f, 8f)
                curveToRelative(-14.67f, -25.9f, -40f, -38.79f, -41.15f, -39.37f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                curveTo(124.18f, 19.21f, 98.84f, 32.1f, 84.17f, 58f)
                arcTo(85.52f, 85.52f, 0f, false, false, 48f, 50f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(96f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, 80f, 85.77f)
                verticalLineToRelative(40.52f)
                lineTo(82.68f, 202.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 10.74f)
                lineToRelative(48f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 5.36f, 0f)
                lineToRelative(48f, -24f)
                arcToRelative(6f, 6f, 0f, true, false, -5.36f, -10.74f)
                lineTo(134f, 222.29f)
                verticalLineTo(181.77f)
                arcTo(86.1f, 86.1f, 0f, false, false, 214f, 96f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 208f, 50f)
                close()
                moveTo(128f, 30.88f)
                curveToRelative(6.46f, 3.84f, 23.07f, 15f, 33.33f, 32.94f)
                arcTo(86.5f, 86.5f, 0f, false, false, 128f, 104.5f)
                arcTo(86.5f, 86.5f, 0f, false, false, 94.67f, 63.82f)
                curveTo(104.93f, 45.83f, 121.54f, 34.71f, 128f, 30.88f)
                close()
                moveTo(54f, 96f)
                verticalLineTo(62.24f)
                arcTo(74.11f, 74.11f, 0f, false, true, 122f, 136f)
                verticalLineToRelative(33.76f)
                arcTo(74.1f, 74.1f, 0f, false, true, 54f, 96f)
                close()
                moveToRelative(148f, 0f)
                arcToRelative(74.1f, 74.1f, 0f, false, true, -68f, 73.76f)
                verticalLineTo(136f)
                arcToRelative(74.11f, 74.11f, 0f, false, true, 68f, -73.76f)
                close()
            }
        }.build()
        return _FlowerTulip!!
    }

@Suppress("ObjectPropertyName")
private var _FlowerTulip: ImageVector? = null
