package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashCheckmark24: ImageVector
    get() {
        if (_FlashCheckmark24 != null) {
            return _FlashCheckmark24!!
        }
        _FlashCheckmark24 = ImageVector.Builder(
            name = "FlashCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.42f, 2.83f)
                curveTo(7.6f, 2.33f, 8.07f, 2f, 8.6f, 2f)
                horizontalLineToRelative(6.46f)
                curveToRelative(0.85f, 0f, 1.45f, 0.84f, 1.18f, 1.65f)
                lineTo(14.8f, 8f)
                horizontalLineToRelative(3.96f)
                curveToRelative(1.1f, 0f, 1.66f, 1.33f, 0.9f, 2.12f)
                lineToRelative(-0.96f, 0.99f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -2.04f, -0.06f)
                lineToRelative(1.5f, -1.55f)
                horizontalLineToRelative(-4.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.71f, -0.99f)
                lineTo(14.7f, 3.5f)
                horizontalLineTo(8.78f)
                lineToRelative(-3.26f, 9.16f)
                curveToRelative(-0.06f, 0.16f, 0.06f, 0.33f, 0.23f, 0.33f)
                lineToRelative(2.5f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.73f, 0.91f)
                lineTo(7.51f, 20.5f)
                lineToRelative(3.52f, -3.63f)
                arcToRelative(6.57f, 6.57f, 0f, false, false, 0.12f, 2.03f)
                lineToRelative(-2.56f, 2.65f)
                curveToRelative(-1.06f, 1.08f, -2.88f, 0.1f, -2.55f, -1.38f)
                lineToRelative(1.27f, -5.66f)
                lineToRelative(-1.57f, -0.01f)
                curveToRelative(-1.2f, 0f, -2.04f, -1.2f, -1.64f, -2.34f)
                lineToRelative(3.32f, -9.32f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _FlashCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _FlashCheckmark24: ImageVector? = null
