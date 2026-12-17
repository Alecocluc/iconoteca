package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SaveEdit20: ImageVector
    get() {
        if (_SaveEdit20 != null) {
            return _SaveEdit20!!
        }
        _SaveEdit20 = ImageVector.Builder(
            name = "SaveEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                lineToRelative(0.06f, -0.35f)
                lineToRelative(0.16f, -0.65f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5.44f)
                lineToRelative(1f, -1f)
                horizontalLineTo(6.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                curveTo(6f, 7.33f, 6.67f, 8f, 7.5f, 8f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.38f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 0.3f)
                lineToRelative(1.63f, 1.61f)
                arcToRelative(1f, 1f, 0f, false, true, 0.29f, 0.71f)
                verticalLineTo(8f)
                curveToRelative(0.34f, -0.01f, 0.68f, 0.03f, 1f, 0.13f)
                verticalLineToRelative(-1.5f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(14.8f, 3.59f)
                arcTo(2f, 2f, 0f, false, false, 13.38f, 3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(2f, 3.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.8f, 3.05f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _SaveEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _SaveEdit20: ImageVector? = null
