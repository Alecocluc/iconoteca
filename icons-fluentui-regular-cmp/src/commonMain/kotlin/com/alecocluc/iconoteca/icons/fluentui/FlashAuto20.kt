package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashAuto20: ImageVector
    get() {
        if (_FlashAuto20 != null) {
            return _FlashAuto20!!
        }
        _FlashAuto20 = ImageVector.Builder(
            name = "FlashAuto20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.2f, 2.77f)
                curveTo(6.31f, 2.31f, 6.73f, 2f, 7.2f, 2f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.73f, 0f, 1.24f, 0.71f, 1f, 1.4f)
                lineTo(12.22f, 7f)
                horizontalLineToRelative(2.56f)
                curveToRelative(0.85f, 0f, 1.3f, 0.92f, 0.93f, 1.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.88f, -0.57f)
                arcToRelative(0.07f, 0.07f, 0f, false, false, -0.02f, -0.02f)
                lineTo(14.77f, 8f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.67f)
                lineToRelative(1.5f, -4.25f)
                arcToRelative(0.06f, 0.06f, 0f, false, false, -0.07f, -0.08f)
                horizontalLineTo(7.21f)
                arcToRelative(0.06f, 0.06f, 0f, false, false, -0.06f, 0.05f)
                lineTo(4.9f, 10.92f)
                curveToRelative(0f, 0.04f, 0.02f, 0.08f, 0.06f, 0.08f)
                horizontalLineToRelative(1.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.49f, 0.62f)
                lineToRelative(-1.33f, 5.3f)
                verticalLineToRelative(0.04f)
                lineToRelative(0.03f, 0.03f)
                lineToRelative(0.04f, 0.01f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.03f, -0.02f)
                lineToRelative(6.4f, -6.55f)
                lineToRelative(-0.86f, 2.32f)
                lineToRelative(-4.82f, 4.92f)
                curveToRelative(-0.76f, 0.79f, -2.06f, 0.06f, -1.8f, -1f)
                lineTo(6.23f, 12f)
                horizontalLineTo(4.96f)
                curveToRelative(-0.7f, 0f, -1.21f, -0.68f, -1.02f, -1.36f)
                lineTo(6.2f, 2.77f)
                close()
                moveTo(14.5f, 9f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, 0.36f)
                lineToRelative(-1f, -2.68f)
                horizontalLineToRelative(-3.06f)
                lineToRelative(-1f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(3f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 14.5f, 9f)
                close()
                moveToRelative(1.15f, 5f)
                lineToRelative(-1.15f, -3.08f)
                lineTo(13.35f, 14f)
                horizontalLineToRelative(2.3f)
                close()
            }
        }.build()
        return _FlashAuto20!!
    }

@Suppress("ObjectPropertyName")
private var _FlashAuto20: ImageVector? = null
