package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.Cloud: ImageVector
    get() {
        if (_Cloud != null) {
            return _Cloud!!
        }
        _Cloud = ImageVector.Builder(
            name = "Cloud",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.406f, 3.342f)
                arcTo(5.53f, 5.53f, 0f, false, true, 8f, 2f)
                curveToRelative(2.69f, 0f, 4.923f, 2f, 5.166f, 4.579f)
                curveTo(14.758f, 6.804f, 16f, 8.137f, 16f, 9.773f)
                curveTo(16f, 11.569f, 14.502f, 13f, 12.687f, 13f)
                horizontalLineTo(3.781f)
                curveTo(1.708f, 13f, 0f, 11.366f, 0f, 9.318f)
                curveToRelative(0f, -1.763f, 1.266f, -3.223f, 2.942f, -3.593f)
                curveToRelative(0.143f, -0.863f, 0.698f, -1.723f, 1.464f, -2.383f)
            }
        }.build()
        return _Cloud!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud: ImageVector? = null
