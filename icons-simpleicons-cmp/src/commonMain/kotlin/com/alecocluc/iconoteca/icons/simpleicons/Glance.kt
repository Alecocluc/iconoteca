package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Glance: ImageVector
    get() {
        if (_Glance != null) {
            return _Glance!!
        }
        _Glance = ImageVector.Builder(
            name = "Glance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.77f, 0f)
                arcTo(2.763f, 2.763f, 0f, false, false, 0f, 2.77f)
                verticalLineToRelative(18.46f)
                arcTo(2.763f, 2.763f, 0f, false, false, 2.77f, 24f)
                horizontalLineToRelative(18.46f)
                arcTo(2.763f, 2.763f, 0f, false, false, 24f, 21.23f)
                verticalLineTo(2.77f)
                arcTo(2.763f, 2.763f, 0f, false, false, 21.23f, 0f)
                close()
                moveToRelative(0.922f, 1.846f)
                horizontalLineToRelative(5.539f)
                curveToRelative(1.023f, 0f, 1.846f, 0.824f, 1.846f, 1.846f)
                verticalLineToRelative(16.616f)
                arcToRelative(1.842f, 1.842f, 0f, false, true, -1.846f, 1.846f)
                horizontalLineTo(3.692f)
                arcToRelative(1.842f, 1.842f, 0f, false, true, -1.846f, -1.846f)
                verticalLineTo(3.692f)
                curveToRelative(0f, -1.022f, 0.824f, -1.846f, 1.846f, -1.846f)
                close()
                moveToRelative(11.077f, 0f)
                horizontalLineToRelative(5.539f)
                curveToRelative(1.022f, 0f, 1.846f, 0.824f, 1.846f, 1.846f)
                verticalLineToRelative(5.539f)
                arcToRelative(1.842f, 1.842f, 0f, false, true, -1.846f, 1.846f)
                horizontalLineToRelative(-5.539f)
                arcToRelative(1.842f, 1.842f, 0f, false, true, -1.846f, -1.846f)
                verticalLineTo(3.692f)
                curveToRelative(0f, -1.022f, 0.823f, -1.846f, 1.846f, -1.846f)
                close()
                moveToRelative(1.226f, 1.846f)
                lineToRelative(-0.946f, 0.961f)
                horizontalLineToRelative(2.964f)
                curveToRelative(0.148f, 0f, 0.29f, -0.005f, 0.423f, -0.012f)
                arcToRelative(0.78f, 0.78f, 0f, false, false, 0.312f, -0.089f)
                lineTo(14.77f, 8.528f)
                lineToRelative(0.725f, 0.703f)
                lineToRelative(3.923f, -3.941f)
                arcToRelative(1.031f, 1.031f, 0f, false, false, -0.1f, 0.322f)
                arcToRelative(3.265f, 3.265f, 0f, false, false, -0.023f, 0.38f)
                verticalLineToRelative(3.071f)
                lineToRelative(1.014f, -1.004f)
                verticalLineTo(3.692f)
                close()
                moveToRelative(-1.226f, 9.231f)
                horizontalLineToRelative(5.539f)
                curveToRelative(1.022f, 0f, 1.846f, 0.823f, 1.846f, 1.846f)
                verticalLineToRelative(5.539f)
                arcToRelative(1.842f, 1.842f, 0f, false, true, -1.846f, 1.846f)
                horizontalLineToRelative(-5.539f)
                arcToRelative(1.842f, 1.842f, 0f, false, true, -1.846f, -1.846f)
                verticalLineToRelative(-5.539f)
                curveToRelative(0f, -1.023f, 0.823f, -1.846f, 1.846f, -1.846f)
                close()
            }
        }.build()
        return _Glance!!
    }

@Suppress("ObjectPropertyName")
private var _Glance: ImageVector? = null
