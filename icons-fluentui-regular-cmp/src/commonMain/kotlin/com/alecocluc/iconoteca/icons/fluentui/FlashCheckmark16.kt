package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashCheckmark16: ImageVector
    get() {
        if (_FlashCheckmark16 != null) {
            return _FlashCheckmark16!!
        }
        _FlashCheckmark16 = ImageVector.Builder(
            name = "FlashCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.91f, 1.71f)
                arcTo(1f, 1f, 0f, false, true, 3.87f, 1f)
                horizontalLineToRelative(4.4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 1.35f)
                lineTo(8.21f, 5f)
                horizontalLineToRelative(2.04f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -2.88f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.34f, -0.66f)
                lineTo(8.27f, 2f)
                horizontalLineToRelative(-4.4f)
                lineTo(2.08f, 8f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.64f)
                lineTo(3f, 13.67f)
                arcToRelative(0.23f, 0.23f, 0f, false, false, 0f, 0.17f)
                curveToRelative(0.03f, 0.05f, 0.07f, 0.1f, 0.12f, 0.12f)
                curveToRelative(0.06f, 0.03f, 0.12f, 0.04f, 0.17f, 0.03f)
                curveToRelative(0.04f, 0f, 0.1f, -0.03f, 0.14f, -0.1f)
                lineToRelative(1.7f, -2.13f)
                curveToRelative(0.1f, 0.39f, 0.23f, 0.76f, 0.4f, 1.11f)
                lineToRelative(-1.31f, 1.65f)
                curveToRelative(-0.86f, 1.07f, -2.56f, 0.18f, -2.18f, -1.13f)
                lineTo(3.33f, 9f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, -0.96f)
                lineTo(2.9f, 1.7f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.85f, -1.85f)
                lineTo(9.5f, 11.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                close()
            }
        }.build()
        return _FlashCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _FlashCheckmark16: ImageVector? = null
