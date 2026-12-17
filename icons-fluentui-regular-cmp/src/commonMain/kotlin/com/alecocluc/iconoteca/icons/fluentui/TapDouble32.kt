package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TapDouble32: ImageVector
    get() {
        if (_TapDouble32 != null) {
            return _TapDouble32!!
        }
        _TapDouble32 = ImageVector.Builder(
            name = "TapDouble32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 15.58f, 2.56f)
                curveToRelative(0.67f, 0.2f, 1.27f, 0.52f, 1.8f, 0.92f)
                arcTo(10f, 10f, 0f, true, false, 7.3f, 16.93f)
                curveToRelative(0.5f, -0.46f, 1.07f, -0.81f, 1.7f, -1.06f)
                arcTo(7.96f, 7.96f, 0f, false, true, 8f, 12f)
                close()
                moveToRelative(14.5f, 0f)
                curveToRelative(0f, 0.79f, -0.14f, 1.55f, -0.4f, 2.25f)
                lineToRelative(-1.6f, -0.31f)
                verticalLineTo(12f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0.18f)
                verticalLineToRelative(3.33f)
                arcToRelative(5.45f, 5.45f, 0f, false, false, -0.97f, 0f)
                arcTo(6.5f, 6.5f, 0f, true, true, 22.5f, 12f)
                close()
                moveTo(15f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.48f, 0.34f, 0.9f, 0.81f, 0.98f)
                lineToRelative(4.57f, 0.89f)
                arcToRelative(2f, 2f, 0f, false, true, 1.55f, 2.49f)
                lineToRelative(-1.52f, 5.53f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 0.73f)
                lineToRelative(-4.76f, 0.38f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(0.17f, 0.17f, 0f, false, true, -0.05f, -0.08f)
                curveToRelative(-0.78f, -2.15f, -2.68f, -4.74f, -7.6f, -6.56f)
                arcToRelative(2f, 2f, 0f, false, true, 2.68f, -1.21f)
                lineToRelative(1.83f, 0.77f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -0.92f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(1f, -3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(5.5f)
                lineToRelative(-0.45f, -0.2f)
                arcToRelative(4f, 4f, 0f, false, false, -5.4f, 2.65f)
                lineToRelative(-0.1f, 0.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.97f, 1.82f)
                curveToRelative(4.74f, 1.65f, 6.22f, 3.92f, 6.8f, 5.5f)
                curveToRelative(0.3f, 0.82f, 1.11f, 1.48f, 2.11f, 1.4f)
                lineToRelative(4.76f, -0.39f)
                arcToRelative(3f, 3f, 0f, false, false, 2.65f, -2.2f)
                lineToRelative(1.52f, -5.52f)
                arcToRelative(4f, 4f, 0f, false, false, -3.1f, -4.99f)
                lineTo(19f, 15.18f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _TapDouble32!!
    }

@Suppress("ObjectPropertyName")
private var _TapDouble32: ImageVector? = null
