package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandLeft16: ImageVector
    get() {
        if (_HandLeft16 != null) {
            return _HandLeft16!!
        }
        _HandLeft16 = ImageVector.Builder(
            name = "HandLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 0.81f, -0.34f, 1.71f, -0.74f, 2.5f)
                curveToRelative(-0.41f, 0.79f, -0.9f, 1.53f, -1.29f, 2.05f)
                curveToRelative(-0.45f, 0.62f, -1.17f, 0.95f, -1.9f, 0.95f)
                horizontalLineTo(7.73f)
                curveToRelative(-0.96f, 0f, -1.8f, -0.54f, -2.26f, -1.34f)
                arcToRelative(35.67f, 35.67f, 0f, false, false, -3.34f, -4.82f)
                lineToRelative(-0.02f, -0.01f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.03f, -0.67f)
                curveToRelative(0.35f, -0.35f, 0.76f, -0.5f, 1.18f, -0.49f)
                curveToRelative(0.4f, 0.01f, 0.78f, 0.16f, 1.1f, 0.34f)
                curveToRelative(0.2f, 0.11f, 0.4f, 0.24f, 0.57f, 0.38f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(1.75f)
                close()
            }
        }.build()
        return _HandLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _HandLeft16: ImageVector? = null
