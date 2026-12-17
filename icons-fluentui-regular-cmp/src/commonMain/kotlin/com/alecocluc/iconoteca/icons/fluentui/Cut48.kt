package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cut48: ImageVector
    get() {
        if (_Cut48 != null) {
            return _Cut48!!
        }
        _Cut48 = ImageVector.Builder(
            name = "Cut48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.8f, 4.21f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.74f, 0.35f)
                lineToRelative(16.12f, 24.17f)
                arcToRelative(8f, 8f, 0f, true, true, -2.08f, 1.4f)
                lineTo(24f, 23.24f)
                lineToRelative(-4.58f, 6.87f)
                arcToRelative(8f, 8f, 0f, true, true, -2.08f, -1.4f)
                lineToRelative(5.16f, -7.72f)
                lineTo(12.46f, 5.94f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.35f, -1.73f)
                close()
                moveTo(14f, 30.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 3.32f, 1.12f)
                lineToRelative(-0.27f, -0.2f)
                arcTo(5.47f, 5.47f, 0f, false, false, 14f, 30.5f)
                close()
                moveToRelative(20f, 0f)
                curveToRelative(-1.13f, 0f, -2.18f, 0.34f, -3.05f, 0.92f)
                lineToRelative(-0.27f, 0.2f)
                arcTo(5.49f, 5.49f, 0f, true, false, 34f, 30.5f)
                close()
                moveToRelative(-0.54f, -25.94f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.08f, 1.38f)
                lineTo(26.7f, 19.2f)
                lineToRelative(-1.5f, -2.26f)
                lineToRelative(8.26f, -12.38f)
                close()
            }
        }.build()
        return _Cut48!!
    }

@Suppress("ObjectPropertyName")
private var _Cut48: ImageVector? = null
