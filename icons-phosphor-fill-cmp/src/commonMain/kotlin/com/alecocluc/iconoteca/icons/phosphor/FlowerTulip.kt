package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FlowerTulip: ImageVector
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
                moveTo(208f, 48f)
                arcToRelative(87.48f, 87.48f, 0f, false, false, -35.36f, 7.43f)
                curveToRelative(-15.1f, -25.37f, -39.92f, -38f, -41.06f, -38.59f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                curveToRelative(-1.14f, 0.58f, -26f, 13.22f, -41.06f, 38.59f)
                arcTo(87.48f, 87.48f, 0f, false, false, 48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(88.11f, 88.11f, 0f, false, false, 80f, 87.63f)
                verticalLineToRelative(35.43f)
                lineTo(83.58f, 200.84f)
                arcToRelative(8f, 8f, 0f, true, false, -7.16f, 14.32f)
                lineToRelative(48f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 0f)
                lineToRelative(48f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, -14.32f)
                lineTo(136f, 219.06f)
                verticalLineTo(183.63f)
                arcTo(88.11f, 88.11f, 0f, false, false, 216f, 96f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 208f, 48f)
                close()
                moveTo(56f, 96f)
                verticalLineTo(64.44f)
                arcTo(72.1f, 72.1f, 0f, false, true, 120f, 136f)
                verticalLineToRelative(31.56f)
                arcTo(72.1f, 72.1f, 0f, false, true, 56f, 96f)
                close()
                moveToRelative(144f, 0f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, -64f, 71.56f)
                verticalLineTo(136f)
                arcToRelative(72.1f, 72.1f, 0f, false, true, 64f, -71.56f)
                close()
            }
        }.build()
        return _FlowerTulip!!
    }

@Suppress("ObjectPropertyName")
private var _FlowerTulip: ImageVector? = null
