package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Hotjar: ImageVector
    get() {
        if (_Hotjar != null) {
            return _Hotjar!!
        }
        _Hotjar = ImageVector.Builder(
            name = "Hotjar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(361.8f, 0f)
                curveToRelative(0f, 131.6f, -80.7f, 176.8f, -140.2f, 209.4f)
                curveToRelative(-0.6f, 0.3f, -1.1f, 0.6f, -1.6f, 0.9f)
                curveToRelative(-53.8f, 30.2f, -88.7f, 49.8f, -89.6f, 122f)
                lineToRelative(-98.1f, 0f)
                curveToRelative(0f, -131.5f, 80.7f, -176.7f, 140.2f, -209.3f)
                curveToRelative(54.8f, -29.8f, 90.3f, -50f, 90.3f, -123f)
                lineToRelative(99f, 0f)
                close()
                moveTo(301.3f, 302.6f)
                curveToRelative(54.8f, -29.8f, 90.3f, -50f, 90.3f, -123f)
                lineToRelative(98f, 0f)
                curveToRelative(0f, 131.6f, -80.7f, 176.7f, -140.2f, 209.4f)
                curveToRelative(-54.8f, 29.8f, -90.3f, 50f, -90.3f, 123f)
                lineToRelative(-98f, 0f)
                curveToRelative(0f, -131.6f, 80.7f, -176.8f, 140.2f, -209.4f)
                close()
            }
        }.build()
        return _Hotjar!!
    }

@Suppress("ObjectPropertyName")
private var _Hotjar: ImageVector? = null
