package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.GoogleDrive: ImageVector
    get() {
        if (_GoogleDrive != null) {
            return _GoogleDrive!!
        }
        _GoogleDrive = ImageVector.Builder(
            name = "GoogleDrive",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(339f, 314.9f)
                lineTo(175.4f, 32f)
                lineTo(336.6f, 32f)
                lineTo(500.2f, 314.9f)
                lineTo(339f, 314.9f)
                close()
                moveTo(201.5f, 338.5f)
                lineToRelative(-80.6f, 141.5f)
                lineToRelative(310.5f, 0f)
                lineToRelative(80.6f, -141.5f)
                lineToRelative(-310.5f, 0f)
                close()
                moveTo(154.1f, 67.4f)
                lineTo(0f, 338.5f)
                lineTo(80.6f, 480f)
                lineTo(237f, 208.8f)
                lineTo(154.1f, 67.4f)
                close()
            }
        }.build()
        return _GoogleDrive!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleDrive: ImageVector? = null
