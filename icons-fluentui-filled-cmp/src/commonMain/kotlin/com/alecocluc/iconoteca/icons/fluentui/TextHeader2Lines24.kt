package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader2Lines24: ImageVector
    get() {
        if (_TextHeader2Lines24 != null) {
            return _TextHeader2Lines24!!
        }
        _TextHeader2Lines24 = ImageVector.Builder(
            name = "TextHeader2Lines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.2f, 3.8f)
                curveToRelative(-0.43f, -0.16f, -1.05f, 0.08f, -1.29f, 0.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.82f, -0.82f)
                curveToRelative(0.61f, -1.35f, 2.27f, -2.26f, 3.85f, -1.63f)
                arcToRelative(3.03f, 3.03f, 0f, false, true, 1.45f, 4.37f)
                curveToRelative(-0.31f, 0.5f, -0.74f, 0.93f, -1.14f, 1.29f)
                lineToRelative(-0.77f, 0.63f)
                lineToRelative(-0.42f, 0.35f)
                curveToRelative(-0.18f, 0.15f, -0.33f, 0.29f, -0.45f, 0.41f)
                horizontalLineToRelative(2.64f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -1.37f, 1.04f, -2.32f, 1.77f, -2.93f)
                lineToRelative(0.52f, -0.43f)
                lineToRelative(0.63f, -0.53f)
                curveToRelative(0.36f, -0.31f, 0.61f, -0.59f, 0.78f, -0.85f)
                curveToRelative(0.3f, -0.49f, 0.07f, -1.22f, -0.5f, -1.45f)
                close()
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(-1f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _TextHeader2Lines24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader2Lines24: ImageVector? = null
