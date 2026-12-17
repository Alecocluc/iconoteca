package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CubeCheckmark32: ImageVector
    get() {
        if (_CubeCheckmark32 != null) {
            return _CubeCheckmark32!!
        }
        _CubeCheckmark32 = ImageVector.Builder(
            name = "CubeCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 2.76f)
                arcToRelative(6f, 6f, 0f, false, true, 4.3f, 0f)
                lineToRelative(9.93f, 3.81f)
                arcTo(3f, 3f, 0f, false, true, 30f, 9.37f)
                verticalLineToRelative(7.97f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, -13f, -1.05f)
                verticalLineToRelative(-1.63f)
                lineToRelative(6.4f, -2.74f)
                arcToRelative(1f, 1f, 0f, true, false, -0.8f, -1.84f)
                lineTo(16f, 12.91f)
                lineToRelative(-6.6f, -2.83f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 1.84f)
                lineToRelative(6.4f, 2.74f)
                verticalLineToRelative(4.21f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, 1.86f, 10.71f)
                arcToRelative(6f, 6f, 0f, false, true, -3.01f, -0.34f)
                lineToRelative(-9.93f, -3.81f)
                arcTo(3f, 3f, 0f, false, true, 2f, 22.63f)
                verticalLineTo(9.37f)
                arcToRelative(3f, 3f, 0f, false, true, 1.92f, -2.8f)
                lineToRelative(9.93f, -3.81f)
                close()
                moveTo(23f, 15.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-0.72f, 11.03f)
                lineToRelative(5.25f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                close()
            }
        }.build()
        return _CubeCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _CubeCheckmark32: ImageVector? = null
