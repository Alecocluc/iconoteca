package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FlowerTulip: ImageVector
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
                moveTo(208f, 52f)
                arcToRelative(83.5f, 83.5f, 0f, false, false, -37f, 8.62f)
                curveToRelative(-14.2f, -26.46f, -40f, -39.63f, -41.19f, -40.2f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                curveToRelative(-1.14f, 0.57f, -27f, 13.74f, -41.19f, 40.2f)
                arcTo(83.5f, 83.5f, 0f, false, false, 48f, 52f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(96f)
                arcToRelative(84.1f, 84.1f, 0f, false, false, 80f, 83.9f)
                verticalLineToRelative(45.63f)
                lineTo(81.79f, 204.42f)
                arcToRelative(4f, 4f, 0f, true, false, -3.58f, 7.16f)
                lineToRelative(48f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineToRelative(48f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, -7.16f)
                lineTo(132f, 225.53f)
                verticalLineTo(179.9f)
                arcTo(84.1f, 84.1f, 0f, false, false, 212f, 96f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 208f, 52f)
                close()
                moveTo(128f, 28.56f)
                curveToRelative(5.91f, 3.37f, 25f, 15.45f, 36f, 35.93f)
                arcToRelative(84.46f, 84.46f, 0f, false, false, -36f, 45.92f)
                arcTo(84.46f, 84.46f, 0f, false, false, 92f, 64.49f)
                curveTo(103f, 44.07f, 122.1f, 31.94f, 128f, 28.56f)
                close()
                moveTo(52f, 96f)
                verticalLineTo(60.1f)
                arcTo(76.11f, 76.11f, 0f, false, true, 124f, 136f)
                verticalLineToRelative(35.9f)
                arcTo(76.11f, 76.11f, 0f, false, true, 52f, 96f)
                close()
                moveToRelative(152f, 0f)
                arcToRelative(76.11f, 76.11f, 0f, false, true, -72f, 75.9f)
                verticalLineTo(136f)
                arcToRelative(76.11f, 76.11f, 0f, false, true, 72f, -75.9f)
                close()
            }
        }.build()
        return _FlowerTulip!!
    }

@Suppress("ObjectPropertyName")
private var _FlowerTulip: ImageVector? = null
