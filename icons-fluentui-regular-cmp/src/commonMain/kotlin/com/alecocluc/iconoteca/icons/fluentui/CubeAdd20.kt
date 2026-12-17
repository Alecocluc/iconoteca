package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CubeAdd20: ImageVector
    get() {
        if (_CubeAdd20 != null) {
            return _CubeAdd20!!
        }
        _CubeAdd20 = ImageVector.Builder(
            name = "CubeAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.07f, 16.59f)
                curveToRelative(0.13f, 0.05f, 0.26f, 0.1f, 0.4f, 0.12f)
                curveToRelative(0.16f, 0.38f, 0.36f, 0.73f, 0.6f, 1.06f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.37f, -0.25f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, -1.4f)
                verticalLineTo(6.18f)
                curveToRelative(0f, -0.62f, 0.37f, -1.17f, 0.94f, -1.4f)
                lineToRelative(5.76f, -2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.57f, 0.23f, 0.94f, 0.78f, 0.94f, 1.4f)
                verticalLineToRelative(4.08f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(6.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, -0.47f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.86f, 0f)
                lineTo(3.31f, 5.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, 0.47f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.2f, 0.12f, 0.4f, 0.31f, 0.47f)
                lineToRelative(5.76f, 2.3f)
                close()
                moveTo(5.7f, 6.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, 0.92f)
                lineToRelative(4.2f, 1.86f)
                verticalLineToRelative(3.39f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1f, -1.49f)
                verticalLineToRelative(-1.9f)
                lineToRelative(4.2f, -1.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.92f)
                lineTo(10f, 7.95f)
                lineToRelative(-4.3f, -1.9f)
                close()
                moveTo(17f, 18.24f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -5f, -7.48f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5f, 7.48f)
                close()
                moveToRelative(-2.15f, -6.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                close()
            }
        }.build()
        return _CubeAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeAdd20: ImageVector? = null
