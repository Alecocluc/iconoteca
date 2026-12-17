package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Opencart: ImageVector
    get() {
        if (_Opencart != null) {
            return _Opencart!!
        }
        _Opencart = ImageVector.Builder(
            name = "Opencart",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(331.8f, 440.4f)
                arcToRelative(45.8f, 45.8f, 0f, true, true, 91.5f, 0.3f)
                arcToRelative(45.8f, 45.8f, 0f, true, true, -91.5f, -0.3f)
                close()
                moveTo(169.4f, 394.9f)
                arcToRelative(45.7f, 45.7f, 0f, true, false, 0.3f, 91.3f)
                arcToRelative(45.7f, 45.7f, 0f, true, false, -0.3f, -91.3f)
                close()
                moveToRelative(291.7f, -270f)
                curveToRelative(-302.2f, 0f, -379.2f, -12.8f, -461.1f, -99.2f)
                curveToRelative(34.4f, 51.7f, 53.3f, 148.9f, 373.1f, 144.2f)
                curveToRelative(333.3f, -5f, 130f, 86.1f, 70.8f, 188.9f)
                curveToRelative(186.7f, -166.7f, 319.4f, -233.9f, 17.2f, -233.9f)
                close()
            }
        }.build()
        return _Opencart!!
    }

@Suppress("ObjectPropertyName")
private var _Opencart: ImageVector? = null
