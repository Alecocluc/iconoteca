package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Radar20: ImageVector
    get() {
        if (_Radar20 != null) {
            return _Radar20!!
        }
        _Radar20 = ImageVector.Builder(
            name = "Radar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.5f, 3.38f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(7f, 7f, 0f, true, false, 1.17f, 10.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                arcTo(8f, 8f, 0f, true, true, 14.5f, 3.39f)
                close()
                moveToRelative(-2.94f, 2.94f)
                lineToRelative(0.75f, -0.75f)
                arcToRelative(5f, 5f, 0f, true, false, 1.23f, 7.97f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.71f)
                arcToRelative(4f, 4f, 0f, true, true, -1.27f, -6.51f)
                close()
                moveToRelative(4.3f, -2.17f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.5f, 0f, 0.7f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(1f, 1f, 0f, true, true, -0.7f, -0.72f)
                lineToRelative(4.89f, -4.88f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(17f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(16.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(1.5f, 4.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(-2.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
            }
        }.build()
        return _Radar20!!
    }

@Suppress("ObjectPropertyName")
private var _Radar20: ImageVector? = null
