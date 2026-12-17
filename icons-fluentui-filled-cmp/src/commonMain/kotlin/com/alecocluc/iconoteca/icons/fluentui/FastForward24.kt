package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FastForward24: ImageVector
    get() {
        if (_FastForward24 != null) {
            return _FastForward24!!
        }
        _FastForward24 = ImageVector.Builder(
            name = "FastForward24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.97f, 4.36f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 5.5f)
                verticalLineToRelative(4f)
                lineTo(5.47f, 4.35f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3f, 5.51f)
                verticalLineTo(18.5f)
                curveToRelative(0f, 0.88f, 0.7f, 1.48f, 1.46f, 1.5f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.32f, 0f, 0.64f, -0.12f, 0.92f, -0.36f)
                lineToRelative(6.03f, -5.13f)
                verticalLineToRelative(3.99f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.47f, 1.14f)
                lineToRelative(7.41f, -6.3f)
                curveToRelative(0.82f, -0.7f, 0.82f, -1.97f, 0f, -2.67f)
                lineToRelative(-7.4f, -6.3f)
                close()
            }
        }.build()
        return _FastForward24!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward24: ImageVector? = null
