package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashCheckmark16: ImageVector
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
                moveTo(3.87f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.95f, 0.71f)
                lineTo(1.03f, 8.04f)
                curveToRelative(-0.14f, 0.48f, 0.22f, 0.96f, 0.72f, 0.96f)
                horizontalLineToRelative(1.58f)
                lineToRelative(-1.28f, 4.39f)
                curveToRelative(-0.38f, 1.31f, 1.33f, 2.2f, 2.18f, 1.13f)
                lineToRelative(1.3f, -1.64f)
                arcTo(5.5f, 5.5f, 0f, false, true, 10.25f, 5f)
                horizontalLineTo(8.23f)
                lineToRelative(1f, -2.65f)
                arcTo(1f, 1f, 0f, false, false, 8.28f, 1f)
                horizontalLineToRelative(-4.4f)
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
