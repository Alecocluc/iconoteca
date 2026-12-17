package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Bimobject: ImageVector
    get() {
        if (_Bimobject != null) {
            return _Bimobject!!
        }
        _Bimobject = ImageVector.Builder(
            name = "Bimobject",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 32f)
                lineTo(32f, 32f)
                curveTo(14.4f, 32f, 0f, 46.4f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.6f, 14.4f, 32f, 32f, 32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.6f, 0f, 32f, -14.4f, 32f, -32f)
                lineToRelative(0f, -384f)
                curveToRelative(0f, -17.6f, -14.4f, -32f, -32f, -32f)
                close()
                moveTo(352f, 289.4f)
                curveToRelative(0f, 49.4f, -11.4f, 82.6f, -103.8f, 82.6f)
                lineToRelative(-16.9f, 0f)
                curveToRelative(-44.1f, 0f, -62.4f, -14.9f, -70.4f, -38.8f)
                lineToRelative(-0.9f, 0f)
                lineToRelative(0f, 34.8f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -232f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 74.7f)
                lineToRelative(1.1f, 0f)
                curveToRelative(4.6f, -30.5f, 39.7f, -38.8f, 69.7f, -38.8f)
                lineToRelative(17.3f, 0f)
                curveToRelative(92.4f, 0f, 103.8f, 33.1f, 103.8f, 82.5f)
                lineToRelative(0f, 35f)
                lineToRelative(0.1f, 0f)
                close()
                moveToRelative(-64f, -28.9f)
                lineToRelative(0f, 22.9f)
                curveToRelative(0f, 21.7f, -3.4f, 33.8f, -38.4f, 33.8f)
                lineToRelative(-45.3f, 0f)
                curveToRelative(-28.9f, 0f, -44.1f, -6.5f, -44.1f, -35.7f)
                lineToRelative(0f, -19f)
                curveToRelative(0f, -29.3f, 15.2f, -35.7f, 44.1f, -35.7f)
                lineToRelative(45.3f, 0f)
                curveToRelative(35f, -0.2f, 38.4f, 12f, 38.4f, 33.7f)
                close()
            }
        }.build()
        return _Bimobject!!
    }

@Suppress("ObjectPropertyName")
private var _Bimobject: ImageVector? = null
