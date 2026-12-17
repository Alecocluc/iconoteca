package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Call32: ImageVector
    get() {
        if (_Call32 != null) {
            return _Call32!!
        }
        _Call32 = ImageVector.Builder(
            name = "Call32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.43f, 10.52f)
                curveToRelative(-0.38f, -2.52f, 1.39f, -4.78f, 4.1f, -5.6f)
                curveToRelative(1f, -0.31f, 2.06f, 0.21f, 2.43f, 1.19f)
                lineToRelative(0.87f, 2.32f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 2.17f)
                lineToRelative(-2.59f, 2.37f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, 0.94f)
                lineToRelative(0.02f, 0.1f)
                arcToRelative(10.43f, 10.43f, 0f, false, false, 0.33f, 1.17f)
                curveToRelative(0.24f, 0.73f, 0.62f, 1.72f, 1.2f, 2.7f)
                arcToRelative(14.53f, 14.53f, 0f, false, false, 2.58f, 3.26f)
                lineToRelative(0.08f, 0.07f)
                arcToRelative(1f, 1f, 0f, false, false, 0.97f, 0.21f)
                lineToRelative(3.34f, -1.05f)
                arcToRelative(2f, 2f, 0f, false, true, 2.15f, 0.63f)
                lineToRelative(1.58f, 1.93f)
                curveToRelative(0.66f, 0.8f, 0.58f, 1.97f, -0.18f, 2.68f)
                curveToRelative(-2.07f, 1.93f, -4.92f, 2.33f, -6.9f, 0.73f)
                arcToRelative(25.46f, 25.46f, 0f, false, true, -9.16f, -15.82f)
                close()
                moveToRelative(6.08f, 3.53f)
                lineToRelative(2.15f, -1.97f)
                arcToRelative(4f, 4f, 0f, false, false, 1.04f, -4.35f)
                lineToRelative(-0.87f, -2.32f)
                arcTo(3.98f, 3.98f, 0f, false, false, 10.95f, 3f)
                curveToRelative(-3.37f, 1.03f, -6.07f, 4.05f, -5.5f, 7.82f)
                arcToRelative(27.46f, 27.46f, 0f, false, false, 9.88f, 17.09f)
                curveToRelative(2.98f, 2.38f, 6.95f, 1.57f, 9.53f, -0.84f)
                arcToRelative(3.96f, 3.96f, 0f, false, false, 0.36f, -5.41f)
                lineToRelative(-1.59f, -1.93f)
                arcToRelative(4f, 4f, 0f, false, false, -4.29f, -1.27f)
                lineToRelative(-2.77f, 0.87f)
                arcToRelative(13.15f, 13.15f, 0f, false, true, -1.88f, -2.44f)
                arcToRelative(12.54f, 12.54f, 0f, false, true, -1.18f, -2.85f)
                close()
            }
        }.build()
        return _Call32!!
    }

@Suppress("ObjectPropertyName")
private var _Call32: ImageVector? = null
