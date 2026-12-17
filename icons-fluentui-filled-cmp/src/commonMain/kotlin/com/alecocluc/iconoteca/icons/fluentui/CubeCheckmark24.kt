package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeCheckmark24: ImageVector
    get() {
        if (_CubeCheckmark24 != null) {
            return _CubeCheckmark24!!
        }
        _CubeCheckmark24 = ImageVector.Builder(
            name = "CubeCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.4f, 2.51f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.8f, 0f)
                lineTo(3.1f, 5.55f)
                curveToRelative(-0.67f, 0.27f, -1.1f, 0.91f, -1.1f, 1.62f)
                verticalLineToRelative(9.66f)
                curveToRelative(0f, 0.7f, 0.43f, 1.35f, 1.1f, 1.62f)
                lineToRelative(7.5f, 3.04f)
                curveToRelative(0.62f, 0.25f, 1.3f, 0.33f, 1.96f, 0.23f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -1.31f, -6.01f)
                verticalLineToRelative(-4.95f)
                lineToRelative(-4.77f, -1.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.54f, -1.41f)
                lineTo(12f, 9.44f)
                lineToRelative(4.98f, -1.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.54f, 1.41f)
                lineToRelative(-4.77f, 1.8f)
                verticalLineToRelative(2.31f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 9.25f, -0.25f)
                verticalLineTo(7.17f)
                curveToRelative(0f, -0.7f, -0.43f, -1.35f, -1.1f, -1.62f)
                lineToRelative(-7.5f, -3.04f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-6.15f, 2.35f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CubeCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _CubeCheckmark24: ImageVector? = null
