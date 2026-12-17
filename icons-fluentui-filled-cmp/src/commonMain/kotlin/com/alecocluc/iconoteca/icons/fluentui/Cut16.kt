package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cut16: ImageVector
    get() {
        if (_Cut16 != null) {
            return _Cut16!!
        }
        _Cut16 = ImageVector.Builder(
            name = "Cut16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.84f, 9.53f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -1.38f, 0.63f)
                lineTo(8f, 7.99f)
                lineToRelative(-1.46f, 2.19f)
                arcTo(2.74f, 2.74f, 0f, false, true, 4.75f, 15f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 0.41f, -5.47f)
                lineToRelative(1.94f, -2.9f)
                lineToRelative(-2.97f, -4.46f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.24f, -0.84f)
                lineToRelative(5.47f, 8.2f)
                close()
                moveTo(3.5f, 12.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                close()
                moveToRelative(6.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0.82f, -1.17f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.8f, 1.17f)
                close()
                moveToRelative(1.67f, -11.12f)
                curveToRelative(0.34f, 0.23f, 0.43f, 0.7f, 0.2f, 1.04f)
                lineTo(9.8f, 5.27f)
                lineToRelative(-0.9f, -1.35f)
                lineToRelative(1.73f, -2.59f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -0.2f)
                close()
            }
        }.build()
        return _Cut16!!
    }

@Suppress("ObjectPropertyName")
private var _Cut16: ImageVector? = null
