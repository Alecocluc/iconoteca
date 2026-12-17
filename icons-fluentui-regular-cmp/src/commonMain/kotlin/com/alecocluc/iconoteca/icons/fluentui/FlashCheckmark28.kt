package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashCheckmark28: ImageVector
    get() {
        if (_FlashCheckmark28 != null) {
            return _FlashCheckmark28!!
        }
        _FlashCheckmark28 = ImageVector.Builder(
            name = "FlashCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.4f, 2.85f)
                curveToRelative(0.2f, -0.51f, 0.7f, -0.85f, 1.25f, -0.85f)
                horizontalLineToRelative(8.52f)
                curveToRelative(0.92f, 0f, 1.57f, 0.92f, 1.25f, 1.8f)
                lineToRelative(-2.1f, 5.7f)
                horizontalLineToRelative(4.84f)
                curveToRelative(1.18f, 0f, 1.78f, 1.42f, 0.96f, 2.26f)
                lineToRelative(-1.31f, 1.35f)
                arcToRelative(7.55f, 7.55f, 0f, false, false, -2.01f, -0.08f)
                lineTo(21.77f, 11f)
                horizontalLineToRelative(-5.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -1f)
                lineToRelative(2.38f, -6.5f)
                horizontalLineTo(9.76f)
                lineTo(5.53f, 14.43f)
                curveToRelative(-0.1f, 0.28f, 0.1f, 0.57f, 0.39f, 0.57f)
                horizontalLineToRelative(3.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.74f, 0.91f)
                lineTo(8.5f, 24.34f)
                verticalLineToRelative(0.09f)
                lineToRelative(0.06f, 0.05f)
                curveToRelative(0.03f, 0.02f, 0.06f, 0.02f, 0.08f, 0.02f)
                curveToRelative(0.01f, 0f, 0.03f, 0f, 0.07f, -0.04f)
                lineToRelative(4.3f, -4.44f)
                arcToRelative(7.6f, 7.6f, 0f, false, false, 0.15f, 2.01f)
                lineTo(9.78f, 25.5f)
                curveToRelative(-1.14f, 1.18f, -3.1f, 0.12f, -2.75f, -1.48f)
                lineTo(8.7f, 16.5f)
                horizontalLineTo(5.92f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -1.79f, -2.6f)
                lineTo(8.41f, 2.84f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-2.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _FlashCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _FlashCheckmark28: ImageVector? = null
