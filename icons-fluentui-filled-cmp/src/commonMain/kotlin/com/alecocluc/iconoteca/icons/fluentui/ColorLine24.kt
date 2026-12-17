package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ColorLine24: ImageVector
    get() {
        if (_ColorLine24 != null) {
            return _ColorLine24!!
        }
        _ColorLine24 = ImageVector.Builder(
            name = "ColorLine24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.38f, 14f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-6.45f)
                lineToRelative(-1.32f, 1.31f)
                curveToRelative(-0.38f, 0.38f, -0.85f, 0.66f, -1.36f, 0.82f)
                lineToRelative(-4.3f, 1.29f)
                arcToRelative(2f, 2f, 0f, false, true, -2.47f, -2.53f)
                lineToRelative(0.28f, -0.89f)
                close()
                moveTo(18.65f, 2.94f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 0f, 4.56f)
                lineToRelative(-7.13f, 7.1f)
                curveToRelative(-0.26f, 0.27f, -0.58f, 0.46f, -0.94f, 0.57f)
                lineToRelative(-4.3f, 1.29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.23f, -1.27f)
                lineToRelative(1.36f, -4.22f)
                curveToRelative(0.1f, -0.35f, 0.3f, -0.65f, 0.55f, -0.9f)
                lineToRelative(7.13f, -7.13f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 4.56f, 0f)
                close()
            }
        }.build()
        return _ColorLine24!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLine24: ImageVector? = null
