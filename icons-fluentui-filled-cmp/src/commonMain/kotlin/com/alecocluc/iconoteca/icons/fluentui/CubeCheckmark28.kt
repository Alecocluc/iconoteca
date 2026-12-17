package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeCheckmark28: ImageVector
    get() {
        if (_CubeCheckmark28 != null) {
            return _CubeCheckmark28!!
        }
        _CubeCheckmark28 = ImageVector.Builder(
            name = "CubeCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.8f, 2.73f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.4f, 0f)
                lineToRelative(8.76f, 3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 26f, 9.25f)
                verticalLineToRelative(6.15f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -11.25f, 0.28f)
                verticalLineTo(13f)
                lineToRelative(5.8f, -2.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.6f, -1.37f)
                lineTo(14f, 11.7f)
                lineTo(8.05f, 9.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.6f, 1.37f)
                lineToRelative(5.8f, 2.55f)
                verticalLineToRelative(5.58f)
                arcToRelative(7.51f, 7.51f, 0f, false, false, 1.57f, 6.83f)
                curveToRelative(-0.67f, 0.18f, -1.38f, 0.13f, -2.03f, -0.13f)
                lineToRelative(-8.75f, -3.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 18.76f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -1.34f, 0.8f, -2.53f, 2.04f, -3.03f)
                lineToRelative(8.75f, -3.5f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-7.65f, 2.85f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CubeCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _CubeCheckmark28: ImageVector? = null
