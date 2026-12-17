package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallPark24: ImageVector
    get() {
        if (_CallPark24 != null) {
            return _CallPark24!!
        }
        _CallPark24 = ImageVector.Builder(
            name = "CallPark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.37f, 3.31f)
                lineToRelative(0.86f, 2.03f)
                curveToRelative(0.37f, 0.88f, 0.16f, 1.92f, -0.52f, 2.57f)
                lineToRelative(-1.9f, 1.8f)
                arcToRelative(8.01f, 8.01f, 0f, false, false, 1.1f, 3.17f)
                arcToRelative(8.68f, 8.68f, 0f, false, false, 2.26f, 2.6f)
                lineToRelative(2.28f, -0.76f)
                curveToRelative(0.86f, -0.29f, 1.8f, 0.04f, 2.33f, 0.82f)
                lineToRelative(1.23f, 1.81f)
                curveToRelative(0.62f, 0.9f, 0.5f, 2.15f, -0.26f, 2.92f)
                lineToRelative(-0.81f, 0.82f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, -3.06f, 0.77f)
                curveToRelative(-2.53f, -0.79f, -4.87f, -3.14f, -7f, -7.05f)
                curveTo(3.75f, 10.9f, 3f, 7.57f, 3.62f, 4.84f)
                arcToRelative(3.26f, 3.26f, 0f, false, true, 2.15f, -2.4f)
                lineToRelative(1.08f, -0.34f)
                curveToRelative(1f, -0.33f, 2.09f, 0.2f, 2.52f, 1.21f)
                close()
                moveTo(14.75f, 2f)
                horizontalLineToRelative(2.5f)
                curveTo(19.64f, 2f, 21f, 3.14f, 21f, 5.25f)
                curveToRelative(0f, 2.04f, -1.28f, 3.17f, -3.52f, 3.24f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(2.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(2.5f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(2.5f, 1.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.75f)
                curveToRelative(1.61f, 0f, 2.25f, -0.53f, 2.25f, -1.75f)
                curveToRelative(0f, -1.17f, -0.59f, -1.7f, -2.06f, -1.75f)
                horizontalLineToRelative(-0.2f)
                close()
            }
        }.build()
        return _CallPark24!!
    }

@Suppress("ObjectPropertyName")
private var _CallPark24: ImageVector? = null
