package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Jxl: ImageVector
    get() {
        if (_Jxl != null) {
            return _Jxl!!
        }
        _Jxl = ImageVector.Builder(
            name = "Jxl",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(412.2f, 32f)
                lineTo(35.8f, 32f)
                curveTo(16f, 32f, 0f, 48f, 0f, 67.8f)
                lineTo(0f, 444.2f)
                curveTo(0f, 464f, 16f, 480f, 35.8f, 480f)
                lineToRelative(376.4f, 0f)
                curveToRelative(19.8f, 0f, 35.8f, -16f, 35.8f, -35.8f)
                lineToRelative(0f, -376.4f)
                curveTo(448f, 48f, 432f, 32f, 412.2f, 32f)
                close()
                moveTo(378.6f, 333.7f)
                curveToRelative(0f, 40.2f, -32.6f, 72.8f, -72.8f, 72.8f)
                lineToRelative(-235.6f, 0f)
                curveToRelative(0f, -40.2f, 32.6f, -72.8f, 72.8f, -72.8f)
                lineToRelative(235.6f, 0f)
                close()
                moveToRelative(0f, -113.9f)
                curveToRelative(0f, 40.2f, -32.6f, 72.8f, -72.8f, 72.8f)
                lineToRelative(-235.6f, 0f)
                curveToRelative(0f, -40.2f, 32.6f, -72.8f, 72.8f, -72.8f)
                lineToRelative(235.6f, 0f)
                close()
                moveToRelative(0f, -113.9f)
                curveToRelative(0f, 40.2f, -32.6f, 72.8f, -72.8f, 72.8f)
                lineToRelative(-235.6f, 0f)
                curveToRelative(0f, -40.2f, 32.6f, -72.8f, 72.8f, -72.8f)
                lineToRelative(235.6f, 0f)
                close()
            }
        }.build()
        return _Jxl!!
    }

@Suppress("ObjectPropertyName")
private var _Jxl: ImageVector? = null
