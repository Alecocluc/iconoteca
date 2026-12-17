package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandRight20: ImageVector
    get() {
        if (_HandRight20 != null) {
            return _HandRight20!!
        }
        _HandRight20 = ImageVector.Builder(
            name = "HandRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(6.5f)
                curveToRelative(0.66f, -0.43f, 1.4f, -0.75f, 2f, -0.75f)
                curveToRelative(0.97f, 0f, 1.79f, 0.32f, 1.98f, 1.12f)
                curveToRelative(0.02f, 0.04f, 0.02f, 0.1f, 0.02f, 0.14f)
                curveToRelative(0f, 0.15f, -0.07f, 0.3f, -0.2f, 0.38f)
                lineToRelative(-1.3f, 0.99f)
                curveToRelative(-1.07f, 0.8f, -2.07f, 1.86f, -2.76f, 2.99f)
                curveToRelative(-0.38f, 0.6f, -0.72f, 1.23f, -1.06f, 1.86f)
                curveToRelative(-0.36f, 0.68f, -0.59f, 1.02f, -1.68f, 1.02f)
                horizontalLineTo(6.95f)
                curveTo(6f, 18f, 5.64f, 17.47f, 5f, 16f)
                arcToRelative(11.7f, 11.7f, 0f, false, true, -1f, -3.5f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
            }
        }.build()
        return _HandRight20!!
    }

@Suppress("ObjectPropertyName")
private var _HandRight20: ImageVector? = null
