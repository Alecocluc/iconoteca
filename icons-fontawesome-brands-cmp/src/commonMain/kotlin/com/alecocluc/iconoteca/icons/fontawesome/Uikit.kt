package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Uikit: ImageVector
    get() {
        if (_Uikit != null) {
            return _Uikit!!
        }
        _Uikit = ImageVector.Builder(
            name = "Uikit",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(443.9f, 128f)
                lineToRelative(0f, 256f)
                lineToRelative(-225.9f, 128f)
                lineToRelative(-218f, -128f)
                lineToRelative(0f, -214.3f)
                lineToRelative(87.6f, 45.1f)
                lineToRelative(0f, 117f)
                lineToRelative(133.5f, 75.5f)
                lineToRelative(135.8f, -75.5f)
                lineToRelative(0f, -151f)
                lineToRelative(-101.1f, -57.6f)
                lineToRelative(87.6f, -53.1f)
                lineToRelative(100.5f, 57.9f)
                close()
                moveTo(308.6f, 49.1f)
                lineToRelative(-84.8f, -49.1f)
                lineToRelative(-88.6f, 54.8f)
                lineToRelative(86f, 47.3f)
                lineToRelative(87.4f, -53f)
                close()
            }
        }.build()
        return _Uikit!!
    }

@Suppress("ObjectPropertyName")
private var _Uikit: ImageVector? = null
