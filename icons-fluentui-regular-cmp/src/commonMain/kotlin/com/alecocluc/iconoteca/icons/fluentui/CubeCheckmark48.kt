package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CubeCheckmark48: ImageVector
    get() {
        if (_CubeCheckmark48 != null) {
            return _CubeCheckmark48!!
        }
        _CubeCheckmark48 = ImageVector.Builder(
            name = "CubeCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 15.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1f, 2.3f)
                lineToRelative(9.5f, 4.17f)
                verticalLineToRelative(7.57f)
                curveToRelative(0.56f, -1.58f, 1.42f, -3.01f, 2.5f, -4.24f)
                verticalLineToRelative(-3.33f)
                lineToRelative(9.5f, -4.18f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1f, -2.29f)
                lineTo(24f, 19.89f)
                lineToRelative(-9.75f, -4.27f)
                close()
                moveToRelative(8.36f, 24.75f)
                curveToRelative(0.38f, 0.15f, 0.79f, 0.24f, 1.2f, 0.26f)
                curveToRelative(0.49f, 0.83f, 1.07f, 1.61f, 1.73f, 2.31f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -3.86f, -0.25f)
                lineToRelative(-15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 32.71f)
                verticalLineTo(15.28f)
                curveToRelative(0f, -1.74f, 1.06f, -3.3f, 2.67f, -3.94f)
                lineToRelative(15f, -6f)
                curveToRelative(1.5f, -0.6f, 3.16f, -0.6f, 4.65f, 0f)
                lineToRelative(15f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 44f, 15.28f)
                verticalLineToRelative(9.34f)
                curveToRelative(-0.75f, -0.72f, -1.6f, -1.36f, -2.5f, -1.88f)
                verticalLineToRelative(-7.46f)
                curveToRelative(0f, -0.71f, -0.44f, -1.36f, -1.1f, -1.62f)
                lineToRelative(-15f, -6f)
                curveToRelative(-0.9f, -0.36f, -1.9f, -0.36f, -2.8f, 0f)
                lineToRelative(-15f, 6f)
                curveToRelative(-0.66f, 0.26f, -1.1f, 0.9f, -1.1f, 1.62f)
                verticalLineToRelative(17.44f)
                curveToRelative(0f, 0.71f, 0.44f, 1.36f, 1.1f, 1.62f)
                lineToRelative(15f, 6f)
                close()
                moveTo(46f, 34f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-12.3f, 4.7f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(33f, 36.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                close()
            }
        }.build()
        return _CubeCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _CubeCheckmark48: ImageVector? = null
