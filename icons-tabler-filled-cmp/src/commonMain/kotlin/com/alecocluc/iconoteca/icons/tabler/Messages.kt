package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Messages: ImageVector
    get() {
        if (_Messages != null) {
            return _Messages!!
        }
        _Messages = ImageVector.Builder(
            name = "Messages",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.901f, 14.995f)
                lineToRelative(-0.044f, -0.006f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.102f, -0.02f)
                lineToRelative(-0.045f, -0.012f)
                lineToRelative(-0.048f, -0.017f)
                lineToRelative(-0.045f, -0.016f)
                lineToRelative(-0.043f, -0.02f)
                lineToRelative(-0.045f, -0.022f)
                lineToRelative(-0.04f, -0.024f)
                lineToRelative(-0.044f, -0.026f)
                lineToRelative(-0.043f, -0.032f)
                lineToRelative(-0.036f, -0.027f)
                arcToRelative(1f, 1f, 0f, false, true, -0.073f, -0.066f)
                lineToRelative(-2.707f, -2.707f)
                horizontalLineToRelative(-6.586f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -0.076f, 0.383f)
                lineToRelative(-0.02f, 0.043f)
                lineToRelative(-0.022f, 0.045f)
                lineToRelative(-0.024f, 0.04f)
                lineToRelative(-0.026f, 0.044f)
                lineToRelative(-0.032f, 0.043f)
                lineToRelative(-0.027f, 0.036f)
                arcToRelative(1f, 1f, 0f, false, true, -0.578f, 0.347f)
                lineToRelative(-0.052f, 0.008f)
                lineToRelative(-0.044f, 0.006f)
                arcToRelative(1f, 1f, 0f, false, true, -0.198f, 0f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 8.999f)
                verticalLineToRelative(1.001f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-6.586f)
                lineToRelative(-2.707f, 2.707f)
                curveToRelative(-0.63f, 0.63f, -1.707f, 0.184f, -1.707f, -0.707f)
                verticalLineToRelative(-10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                close()
            }
        }.build()
        return _Messages!!
    }

@Suppress("ObjectPropertyName")
private var _Messages: ImageVector? = null
