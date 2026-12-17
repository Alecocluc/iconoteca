package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Buysellads: ImageVector
    get() {
        if (_Buysellads != null) {
            return _Buysellads!!
        }
        _Buysellads = ImageVector.Builder(
            name = "Buysellads",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 150.7f)
                lineToRelative(42.9f, 160.7f)
                lineToRelative(-85.8f, 0f)
                lineToRelative(42.9f, -160.7f)
                close()
                moveTo(448f, 80f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 480f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 80f)
                curveTo(0f, 53.5f, 21.5f, 32f, 48f, 32f)
                lineToRelative(352f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                close()
                moveTo(382.7f, 405.3f)
                lineToRelative(-94.5f, -298.7f)
                lineToRelative(-128.4f, 0f)
                lineToRelative(-94.5f, 298.7f)
                lineToRelative(90.7f, 0f)
                lineToRelative(111.7f, -91.6f)
                lineToRelative(24.2f, 91.6f)
                lineToRelative(90.8f, 0f)
                close()
            }
        }.build()
        return _Buysellads!!
    }

@Suppress("ObjectPropertyName")
private var _Buysellads: ImageVector? = null
