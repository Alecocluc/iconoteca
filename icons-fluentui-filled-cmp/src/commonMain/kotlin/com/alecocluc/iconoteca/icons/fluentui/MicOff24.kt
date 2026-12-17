package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicOff24: ImageVector
    get() {
        if (_MicOff24 != null) {
            return _MicOff24!!
        }
        _MicOff24 = ImageVector.Builder(
            name = "MicOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(8f, 9.06f)
                verticalLineTo(12f)
                arcToRelative(4f, 4f, 0f, false, false, 6.25f, 3.3f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, -3.14f, 1.05f)
                horizontalLineToRelative(-0.72f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -5.03f, -5.25f)
                verticalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(0.74f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 6.25f, 6.5f)
                verticalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-2.27f)
                curveToRelative(1.4f, -0.1f, 2.68f, -0.63f, 3.71f, -1.46f)
                lineToRelative(4.26f, 4.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(13.92f, 11.8f)
                lineToRelative(1.14f, 1.14f)
                curveToRelative(0.42f, -0.88f, 0.66f, -1.87f, 0.66f, -2.91f)
                verticalLineToRelative(-0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(0.72f)
                arcToRelative(5.23f, 5.23f, 0f, false, true, -0.3f, 1.54f)
                close()
                moveTo(8.14f, 4.95f)
                lineToRelative(7.79f, 7.79f)
                curveToRelative(0.05f, -0.24f, 0.07f, -0.5f, 0.07f, -0.75f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -7.86f, -1.04f)
                close()
            }
        }.build()
        return _MicOff24!!
    }

@Suppress("ObjectPropertyName")
private var _MicOff24: ImageVector? = null
