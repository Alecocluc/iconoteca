package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalEdit16: ImageVector
    get() {
        if (_DataBarVerticalEdit16 != null) {
            return _DataBarVerticalEdit16!!
        }
        _DataBarVerticalEdit16 = ImageVector.Builder(
            name = "DataBarVerticalEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.81f, 6.55f)
                arcToRelative(1.87f, 1.87f, 0f, false, true, 2.64f, 2.64f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.03f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                lineToRelative(4.83f, -4.83f)
                close()
                moveTo(3.5f, 8f)
                curveTo(4.33f, 8f, 5f, 8.67f, 5f, 9.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-3f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                close()
                moveToRelative(4f, -3f)
                curveTo(8.33f, 5f, 9f, 5.67f, 9f, 6.5f)
                verticalLineToRelative(2.44f)
                lineToRelative(-1f, 1f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.48f)
                arcToRelative(3.2f, 3.2f, 0f, false, false, -0.57f, 1.18f)
                lineToRelative(-0.26f, 1.04f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.17f, -0.7f)
                verticalLineToRelative(-6f)
                curveTo(6f, 5.67f, 6.67f, 5f, 7.5f, 5f)
                close()
                moveToRelative(-4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(8f, -7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1.73f)
                curveToRelative(-0.33f, 0.14f, -0.63f, 0.35f, -0.9f, 0.61f)
                lineToRelative(-0.1f, 0.1f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3.44f)
                lineToRelative(-1f, 1f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _DataBarVerticalEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalEdit16: ImageVector? = null
