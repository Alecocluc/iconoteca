package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeCheckmark48: ImageVector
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
                moveTo(21.68f, 5.33f)
                curveToRelative(1.49f, -0.6f, 3.15f, -0.6f, 4.64f, 0f)
                lineToRelative(15f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 44f, 15.29f)
                verticalLineToRelative(9.34f)
                arcToRelative(12.97f, 12.97f, 0f, false, false, -18.75f, 0.78f)
                verticalLineToRelative(-3.33f)
                lineToRelative(9.5f, -4.18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1f, -2.28f)
                lineTo(24f, 19.88f)
                lineToRelative(-9.75f, -4.27f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1f, 2.28f)
                lineToRelative(9.5f, 4.18f)
                verticalLineToRelative(7.57f)
                arcToRelative(12.98f, 12.98f, 0f, false, false, 2.8f, 13.28f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -3.87f, -0.25f)
                lineToRelative(-15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 32.71f)
                verticalLineTo(15.28f)
                curveToRelative(0f, -1.74f, 1.06f, -3.3f, 2.67f, -3.94f)
                lineToRelative(15f, -6f)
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
