package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Tree: ImageVector
    get() {
        if (_Tree != null) {
            return _Tree!!
        }
        _Tree = ImageVector.Builder(
            name = "Tree",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, -32f)
                curveToRelative(7f, 0f, 13.7f, 3.1f, 18.3f, 8.5f)
                lineToRelative(136f, 160f)
                curveToRelative(6.1f, 7.1f, 7.4f, 17.1f, 3.5f, 25.6f)
                reflectiveCurveTo(369.4f, 176f, 360f, 176f)
                lineToRelative(-24.9f, 0f)
                lineToRelative(75.2f, 88.5f)
                curveToRelative(6.1f, 7.1f, 7.4f, 17.1f, 3.5f, 25.6f)
                reflectiveCurveTo(401.4f, 304f, 392f, 304f)
                lineToRelative(-38.5f, 0f)
                lineToRelative(88.8f, 104.5f)
                curveToRelative(6.1f, 7.1f, 7.4f, 17.1f, 3.5f, 25.6f)
                reflectiveCurveTo(433.4f, 448f, 424f, 448f)
                lineToRelative(-168f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                lineToRelative(-168f, 0f)
                curveToRelative(-9.4f, 0f, -17.9f, -5.4f, -21.8f, -13.9f)
                reflectiveCurveToRelative(-2.6f, -18.5f, 3.5f, -25.6f)
                lineTo(94.5f, 304f)
                lineTo(56f, 304f)
                curveToRelative(-9.4f, 0f, -17.9f, -5.4f, -21.8f, -13.9f)
                reflectiveCurveToRelative(-2.6f, -18.5f, 3.5f, -25.6f)
                lineTo(112.9f, 176f)
                lineTo(88f, 176f)
                curveToRelative(-9.4f, 0f, -17.9f, -5.4f, -21.8f, -13.9f)
                reflectiveCurveToRelative(-2.6f, -18.5f, 3.5f, -25.6f)
                lineToRelative(136f, -160f)
                curveTo(210.3f, -28.9f, 217f, -32f, 224f, -32f)
                close()
            }
        }.build()
        return _Tree!!
    }

@Suppress("ObjectPropertyName")
private var _Tree: ImageVector? = null
