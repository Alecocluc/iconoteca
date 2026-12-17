package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.Click: ImageVector
    get() {
        if (_Click != null) {
            return _Click!!
        }
        _Click = ImageVector.Builder(
            name = "Click",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                moveToRelative(6f, -9f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                moveToRelative(-6.693f, 1.893f)
                lineToRelative(2.2f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.414f, 1.414f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.414f, -1.414f)
                moveToRelative(12.8f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.414f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.414f, -1.414f)
                lineToRelative(2.2f, -2.2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.414f, 0f)
                moveToRelative(-10.6f, 10.6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.414f)
                lineToRelative(-2.2f, 2.2f)
                arcToRelative(1f, 1f, 0f, true, true, -1.414f, -1.414f)
                lineToRelative(2.2f, -2.2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.414f, 0f)
                moveToRelative(3.42f, -4.49f)
                lineToRelative(0.049f, -0.003f)
                lineToRelative(0.098f, 0.003f)
                lineToRelative(0.097f, 0.012f)
                lineToRelative(0.097f, 0.022f)
                lineToRelative(9.048f, 3.014f)
                curveToRelative(0.845f, 0.282f, 0.928f, 1.445f, 0.131f, 1.843f)
                lineToRelative(-3.702f, 1.851f)
                lineToRelative(-1.85f, 3.702f)
                curveToRelative(-0.399f, 0.797f, -1.562f, 0.714f, -1.844f, -0.13f)
                lineToRelative(-3.003f, -9.011f)
                lineToRelative(-0.033f, -0.135f)
                lineToRelative(-0.012f, -0.097f)
                verticalLineToRelative(-0.148f)
                lineToRelative(0.012f, -0.097f)
                lineToRelative(0.022f, -0.097f)
                lineToRelative(0.03f, -0.094f)
                lineToRelative(0.04f, -0.09f)
                lineToRelative(0.05f, -0.084f)
                lineToRelative(0.086f, -0.117f)
                lineToRelative(0.067f, -0.07f)
                lineToRelative(0.037f, -0.034f)
                lineToRelative(0.076f, -0.06f)
                lineToRelative(0.081f, -0.052f)
                lineToRelative(0.087f, -0.043f)
                lineToRelative(0.103f, -0.04f)
                lineToRelative(0.135f, -0.033f)
                close()
            }
        }.build()
        return _Click!!
    }

@Suppress("ObjectPropertyName")
private var _Click: ImageVector? = null
