package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneLoud20: ImageVector
    get() {
        if (_MegaphoneLoud20 != null) {
            return _MegaphoneLoud20!!
        }
        _MegaphoneLoud20 = ImageVector.Builder(
            name = "MegaphoneLoud20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.16f, 1.03f)
                curveToRelative(0.26f, 0.08f, 0.4f, 0.37f, 0.31f, 0.63f)
                lineToRelative(-0.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.32f)
                lineToRelative(0.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.63f, -0.31f)
                close()
                moveToRelative(3.7f, 1.82f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(-10.25f, 0.3f)
                arcToRelative(2f, 2f, 0f, false, true, 3.26f, -0.52f)
                lineToRelative(6.58f, 6.98f)
                arcToRelative(2f, 2f, 0f, false, true, -0.64f, 3.2f)
                lineToRelative(-3.94f, 1.74f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -6.34f, 2.8f)
                lineToRelative(-1.2f, 0.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.67f, -0.3f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.3f, -1.7f)
                lineToRelative(5.47f, -11.5f)
                close()
                moveToRelative(-0.16f, 13.78f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.5f, -1.97f)
                lineToRelative(-4.5f, 1.97f)
                close()
                moveToRelative(2.7f, -13.61f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, 0.25f)
                lineToRelative(-5.46f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 0.57f)
                lineToRelative(1.22f, 1.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.55f, 0.1f)
                lineTo(16.4f, 11.9f)
                arcToRelative(1f, 1f, 0f, false, false, 0.33f, -1.6f)
                lineToRelative(-6.59f, -6.98f)
                close()
                moveTo(17f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _MegaphoneLoud20!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud20: ImageVector? = null
