package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicLink16: ImageVector
    get() {
        if (_MicLink16 != null) {
            return _MicLink16!!
        }
        _MicLink16 = ImageVector.Builder(
            name = "MicLink16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.72f, 2.05f, 1.72f, 2.38f)
                curveToRelative(0.27f, -0.36f, 0.61f, -0.67f, 1f, -0.9f)
                lineToRelative(-0.22f, 0.02f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 8f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.47f, -0.21f, 0.88f, -0.55f, 1.16f)
                curveToRelative(0.33f, -0.1f, 0.68f, -0.16f, 1.05f, -0.16f)
                horizontalLineToRelative(0.3f)
                curveToRelative(0.13f, -0.3f, 0.2f, -0.64f, 0.2f, -1f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 2f)
                close()
                moveToRelative(-1.27f, 9.26f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3f, 4.25f)
                curveToRelative(0.03f, -0.35f, 0.1f, -0.68f, 0.23f, -0.99f)
                close()
                moveTo(8.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _MicLink16!!
    }

@Suppress("ObjectPropertyName")
private var _MicLink16: ImageVector? = null
