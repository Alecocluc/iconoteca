package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ScreenSearchDesktop: ImageVector
    get() {
        if (_ScreenSearchDesktop != null) {
            return _ScreenSearchDesktop!!
        }
        _ScreenSearchDesktop = ImageVector.Builder(
            name = "ScreenSearchDesktop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 18f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(22f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(4f, 16f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(10.01f)
                lineTo(4f, 16f)
                close()
                moveToRelative(5.097f, -6.047f)
                curveToRelative(0f, -1.027f, 0.836f, -1.864f, 1.864f, -1.864f)
                curveToRelative(1.027f, 0f, 1.864f, 0.837f, 1.864f, 1.864f)
                arcToRelative(1.867f, 1.867f, 0f, false, true, -1.864f, 1.864f)
                arcToRelative(1.867f, 1.867f, 0f, false, true, -1.864f, -1.864f)
                close()
                moveToRelative(7.032f, 4.236f)
                lineToRelative(-2.482f, -2.482f)
                arcToRelative(3.19f, 3.19f, 0f, false, false, 0.527f, -1.754f)
                arcTo(3.216f, 3.216f, 0f, false, false, 10.96f, 6.74f)
                arcToRelative(3.217f, 3.217f, 0f, false, false, -3.214f, 3.213f)
                arcToRelative(3.218f, 3.218f, 0f, false, false, 3.214f, 3.214f)
                arcToRelative(3.19f, 3.19f, 0f, false, false, 1.724f, -0.51f)
                lineToRelative(2.489f, 2.487f)
                lineToRelative(0.955f, -0.955f)
                close()
            }
        }.build()
        return _ScreenSearchDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenSearchDesktop: ImageVector? = null
