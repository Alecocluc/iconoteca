package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.SquareFontAwesome: ImageVector
    get() {
        if (_SquareFontAwesome != null) {
            return _SquareFontAwesome!!
        }
        _SquareFontAwesome = ImageVector.Builder(
            name = "SquareFontAwesome",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveToRelative(90f, 122f)
                curveToRelative(0f, 9.3f, -4.8f, 17.4f, -12.1f, 22f)
                lineToRelative(188.9f, 0f)
                curveToRelative(7.3f, 0f, 13.2f, 5.9f, 13.2f, 13.2f)
                curveToRelative(0f, 1.8f, -0.4f, 3.7f, -1.1f, 5.4f)
                lineTo(312f, 264f)
                lineTo(342.9f, 333.4f)
                curveToRelative(0.7f, 1.7f, 1.1f, 3.5f, 1.1f, 5.4f)
                curveToRelative(0f, 7.3f, -5.9f, 13.2f, -13.2f, 13.2f)
                lineToRelative(-186.8f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -209.5f)
                curveToRelative(-6.1f, -4.8f, -10f, -12.2f, -10f, -20.5f)
                curveToRelative(0f, -14.4f, 11.6f, -26f, 26f, -26f)
                reflectiveCurveToRelative(26f, 11.6f, 26f, 26f)
                close()
            }
        }.build()
        return _SquareFontAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _SquareFontAwesome: ImageVector? = null
