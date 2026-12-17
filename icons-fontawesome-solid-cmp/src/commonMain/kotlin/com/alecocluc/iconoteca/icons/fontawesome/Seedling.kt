package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Seedling: ImageVector
    get() {
        if (_Seedling != null) {
            return _Seedling!!
        }
        _Seedling = ImageVector.Builder(
            name = "Seedling",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 32f)
                curveTo(512f, 140.1f, 435.4f, 230.3f, 333.6f, 251.4f)
                curveTo(325.7f, 193.3f, 299.6f, 141f, 261.1f, 100.5f)
                curveTo(301.2f, 40f, 369.9f, 0f, 448f, 0f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                close()
                moveTo(0f, 96f)
                curveTo(0f, 78.3f, 14.3f, 64f, 32f, 64f)
                lineToRelative(32f, 0f)
                curveToRelative(123.7f, 0f, 224f, 100.3f, 224f, 224f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -160f)
                curveTo(100.3f, 320f, 0f, 219.7f, 0f, 96f)
                close()
            }
        }.build()
        return _Seedling!!
    }

@Suppress("ObjectPropertyName")
private var _Seedling: ImageVector? = null
