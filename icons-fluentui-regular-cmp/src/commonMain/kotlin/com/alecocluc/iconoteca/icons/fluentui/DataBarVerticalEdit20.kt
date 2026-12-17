package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalEdit20: ImageVector
    get() {
        if (_DataBarVerticalEdit20 != null) {
            return _DataBarVerticalEdit20!!
        }
        _DataBarVerticalEdit20 = ImageVector.Builder(
            name = "DataBarVerticalEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.81f, 10.55f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.03f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                lineToRelative(4.83f, -4.83f)
                close()
                moveTo(5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(5f, -3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.94f)
                lineToRelative(-1f, 1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.38f, 0.2f, 0.7f, 0.52f, 0.88f)
                lineToRelative(-0.09f, 0.28f)
                lineToRelative(-0.17f, 0.7f)
                arcTo(2f, 2f, 0f, false, true, 8f, 15f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(-5f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(10f, -7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(-0.34f, 0.02f, -0.68f, 0.1f, -1f, 0.23f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(5.94f)
                lineToRelative(-1f, 1f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _DataBarVerticalEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalEdit20: ImageVector? = null
