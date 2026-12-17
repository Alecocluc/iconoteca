package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rider: ImageVector
    get() {
        if (_Rider != null) {
            return _Rider!!
        }
        _Rider = ImageVector.Builder(
            name = "Rider",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(7.031f, 3.113f)
                arcTo(4.063f, 4.063f, 0f, false, true, 9.72f, 4.14f)
                arcToRelative(3.23f, 3.23f, 0f, false, true, 0.84f, 2.28f)
                arcTo(3.16f, 3.16f, 0f, false, true, 8.4f, 9.54f)
                lineToRelative(2.46f, 3.6f)
                horizontalLineTo(8.28f)
                lineTo(6.12f, 9.9f)
                horizontalLineTo(4.38f)
                verticalLineToRelative(3.24f)
                horizontalLineTo(2.16f)
                verticalLineTo(3.12f)
                curveToRelative(1.61f, -0.004f, 3.281f, 0.009f, 4.871f, -0.007f)
                close()
                moveToRelative(5.509f, 0.007f)
                horizontalLineToRelative(3.96f)
                curveToRelative(3.18f, 0f, 5.34f, 2.16f, 5.34f, 5.04f)
                curveToRelative(0f, 2.82f, -2.16f, 5.04f, -5.34f, 5.04f)
                horizontalLineToRelative(-3.96f)
                close()
                moveToRelative(4.069f, 1.976f)
                curveToRelative(-0.607f, 0.01f, -1.235f, 0.004f, -1.849f, 0.004f)
                verticalLineToRelative(6.06f)
                horizontalLineToRelative(1.74f)
                arcToRelative(2.882f, 2.882f, 0f, false, false, 3.06f, -3f)
                arcToRelative(2.897f, 2.897f, 0f, false, false, -2.951f, -3.064f)
                close()
                moveTo(4.319f, 5.1f)
                verticalLineToRelative(2.88f)
                horizontalLineTo(6.6f)
                curveToRelative(1.08f, 0f, 1.68f, -0.6f, 1.68f, -1.44f)
                curveToRelative(0f, -0.96f, -0.66f, -1.44f, -1.74f, -1.44f)
                close()
                moveTo(2.16f, 19.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(21f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Rider!!
    }

@Suppress("ObjectPropertyName")
private var _Rider: ImageVector? = null
