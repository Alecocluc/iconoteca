package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TapSingle32: ImageVector
    get() {
        if (_TapSingle32 != null) {
            return _TapSingle32!!
        }
        _TapSingle32 = ImageVector.Builder(
            name = "TapSingle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                arcToRelative(6f, 6f, 0f, false, false, -4.88f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -2.12f, 0.37f)
                arcToRelative(8f, 8f, 0f, true, true, 14.58f, -1.31f)
                curveToRelative(-0.17f, -0.05f, -0.35f, -0.1f, -0.53f, -0.13f)
                lineToRelative(-1.45f, -0.28f)
                arcTo(5.99f, 5.99f, 0f, false, false, 16f, 5f)
                close()
                moveToRelative(-1f, 6f)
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
                lineTo(19f, 14.18f)
                verticalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
        return _TapSingle32!!
    }

@Suppress("ObjectPropertyName")
private var _TapSingle32: ImageVector? = null
