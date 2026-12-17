package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FlowerTulip: ImageVector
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
                moveTo(208f, 44f)
                arcToRelative(91.55f, 91.55f, 0f, false, false, -33.77f, 6.42f)
                curveToRelative(-15.8f, -24.4f, -39.72f, -36.58f, -40.86f, -37.15f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                curveToRelative(-1.14f, 0.57f, -25.06f, 12.75f, -40.86f, 37.15f)
                arcTo(91.55f, 91.55f, 0f, false, false, 48f, 44f)
                arcTo(12f, 12f, 0f, false, false, 36f, 56f)
                verticalLineTo(96f)
                arcToRelative(92.14f, 92.14f, 0f, false, false, 80f, 91.22f)
                verticalLineToRelative(25.36f)
                lineTo(85.37f, 197.27f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 21.46f)
                lineToRelative(48f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 10.74f, 0f)
                lineToRelative(48f, -24f)
                arcToRelative(12f, 12f, 0f, true, false, -10.74f, -21.46f)
                lineTo(140f, 212.58f)
                verticalLineTo(187.22f)
                arcTo(92.14f, 92.14f, 0f, false, false, 220f, 96f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 208f, 44f)
                close()
                moveToRelative(-80f, -6.06f)
                curveToRelative(6.37f, 4.16f, 17.13f, 12.31f, 25.21f, 24.2f)
                arcTo(92.63f, 92.63f, 0f, false, false, 128f, 90.61f)
                arcToRelative(92.76f, 92.76f, 0f, false, false, -25.21f, -28.47f)
                curveTo(110.87f, 50.25f, 121.63f, 42.1f, 128f, 37.94f)
                close()
                moveTo(60f, 96f)
                verticalLineTo(69.06f)
                arcTo(68.11f, 68.11f, 0f, false, true, 116f, 136f)
                verticalLineToRelative(26.94f)
                arcTo(68.12f, 68.12f, 0f, false, true, 60f, 96f)
                close()
                moveToRelative(136f, 0f)
                arcToRelative(68.12f, 68.12f, 0f, false, true, -56f, 66.94f)
                verticalLineTo(136f)
                arcToRelative(68.11f, 68.11f, 0f, false, true, 56f, -66.94f)
                close()
            }
        }.build()
        return _FlowerTulip!!
    }

@Suppress("ObjectPropertyName")
private var _FlowerTulip: ImageVector? = null
