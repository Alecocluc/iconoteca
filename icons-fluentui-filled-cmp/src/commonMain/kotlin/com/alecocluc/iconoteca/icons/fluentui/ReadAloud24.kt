package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadAloud24: ImageVector
    get() {
        if (_ReadAloud24 != null) {
            return _ReadAloud24!!
        }
        _ReadAloud24 = ImageVector.Builder(
            name = "ReadAloud24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.6f, 2.08f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.49f)
                curveToRelative(0.26f, 0.14f, 0f, 0f, 0f, 0f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(4.9f, 4.9f, 0f, false, true, 0.3f, 0.16f)
                arcToRelative(12.27f, 12.27f, 0f, false, true, 3.11f, 2.5f)
                arcTo(10.75f, 10.75f, 0f, false, true, 22f, 13.13f)
                arcToRelative(1f, 1f, 0f, false, true, -1.98f, -0.26f)
                arcToRelative(8.75f, 8.75f, 0f, false, false, -2.13f, -7.27f)
                arcToRelative(10.27f, 10.27f, 0f, false, false, -2.8f, -2.19f)
                arcToRelative(1f, 1f, 0f, false, true, -0.49f, -1.33f)
                close()
                moveTo(9.92f, 4.63f)
                arcToRelative(1f, 1f, 0f, false, false, -1.86f, 0f)
                lineToRelative(-5.5f, 14f)
                arcToRelative(1f, 1f, 0f, false, false, 1.86f, 0.74f)
                lineTo(6.15f, 15f)
                horizontalLineToRelative(5.7f)
                lineToRelative(1.72f, 4.37f)
                arcToRelative(1f, 1f, 0f, false, false, 1.86f, -0.74f)
                lineToRelative(-5.5f, -14f)
                close()
                moveTo(11.07f, 13f)
                horizontalLineTo(6.93f)
                lineTo(9f, 7.73f)
                lineTo(11.07f, 13f)
                close()
                moveToRelative(4.38f, -7.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 1.8f)
                curveToRelative(0.3f, 0.14f, 0.8f, 0.57f, 1.23f, 1.26f)
                curveToRelative(0.42f, 0.67f, 0.72f, 1.48f, 0.72f, 2.34f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                curveToRelative(0f, -1.31f, -0.45f, -2.5f, -1.03f, -3.41f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, -2.02f, -1.98f)
                close()
            }
        }.build()
        return _ReadAloud24!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud24: ImageVector? = null
