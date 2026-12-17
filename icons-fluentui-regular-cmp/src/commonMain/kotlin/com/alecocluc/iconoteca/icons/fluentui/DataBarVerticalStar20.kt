package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataBarVerticalStar20: ImageVector
    get() {
        if (_DataBarVerticalStar20 != null) {
            return _DataBarVerticalStar20!!
        }
        _DataBarVerticalStar20 = ImageVector.Builder(
            name = "DataBarVerticalStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4.6f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4.02f)
                curveToRelative(-0.34f, 0.03f, -0.68f, 0.1f, -1f, 0.19f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(9.07f, 15.36f)
                curveToRelative(0.09f, 0.57f, 0.26f, 1.1f, 0.5f, 1.6f)
                arcTo(2f, 2f, 0f, false, true, 8f, 15f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(1.6f)
                curveToRelative(-0.36f, 0.18f, -0.7f, 0.4f, -1f, 0.66f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.07f, 0.36f)
                close()
                moveTo(5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(1f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(13f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.02f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-0.47f, 1.53f)
                horizontalLineTo(12f)
                curveToRelative(-0.48f, 0f, -0.69f, 0.65f, -0.3f, 0.95f)
                lineToRelative(1.26f, 0.94f)
                lineToRelative(-0.48f, 1.53f)
                curveToRelative(-0.15f, 0.49f, 0.38f, 0.89f, 0.77f, 0.59f)
                lineToRelative(1.25f, -0.95f)
                lineToRelative(1.25f, 0.95f)
                curveToRelative(0.4f, 0.3f, 0.92f, -0.1f, 0.77f, -0.59f)
                lineToRelative(-0.48f, -1.53f)
                lineToRelative(1.25f, -0.94f)
                curveToRelative(0.4f, -0.3f, 0.2f, -0.95f, -0.3f, -0.95f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.47f, -1.53f)
                close()
            }
        }.build()
        return _DataBarVerticalStar20!!
    }

@Suppress("ObjectPropertyName")
private var _DataBarVerticalStar20: ImageVector? = null
