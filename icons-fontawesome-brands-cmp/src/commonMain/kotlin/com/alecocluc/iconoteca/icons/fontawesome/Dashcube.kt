package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Dashcube: ImageVector
    get() {
        if (_Dashcube != null) {
            return _Dashcube!!
        }
        _Dashcube = ImageVector.Builder(
            name = "Dashcube",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(326.9f, 104f)
                lineToRelative(-216.2f, 0f)
                curveToRelative(-51.1f, 0f, -91.2f, 43.3f, -91.2f, 93.5f)
                lineToRelative(0f, 229.5f)
                curveToRelative(0f, 50.5f, 40.1f, 85f, 91.2f, 85f)
                lineToRelative(227.2f, 0f)
                curveToRelative(51.1f, 0f, 91.2f, -34.5f, 91.2f, -85f)
                lineToRelative(0f, -427f)
                lineToRelative(-102.2f, 104f)
                close()
                moveTo(154.2f, 416.5f)
                curveToRelative(-17.7f, 0f, -32.4f, -15.1f, -32.4f, -32.8f)
                lineToRelative(0f, -142.9f)
                curveToRelative(0f, -17.7f, 14.7f, -32.5f, 32.4f, -32.5f)
                lineToRelative(140.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.8f, 32f, 32.5f)
                lineToRelative(0f, 123.5f)
                lineToRelative(51.1f, 52.3f)
                lineToRelative(-223.8f, 0f)
                lineToRelative(0f, -0.1f)
                close()
            }
        }.build()
        return _Dashcube!!
    }

@Suppress("ObjectPropertyName")
private var _Dashcube: ImageVector? = null
