package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TextRotateUp: ImageVector
    get() {
        if (_TextRotateUp != null) {
            return _TextRotateUp!!
        }
        _TextRotateUp = ImageVector.Builder(
            name = "TextRotateUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                verticalLineToRelative(1.5f)
                lineToRelative(11f, 4.75f)
                verticalLineToRelative(-2.1f)
                lineToRelative(-2.2f, -0.9f)
                verticalLineToRelative(-5f)
                lineToRelative(2.2f, -0.9f)
                verticalLineToRelative(-2.1f)
                lineTo(3f, 12f)
                close()
                moveToRelative(7f, 2.62f)
                lineToRelative(-5.02f, -1.87f)
                lineTo(10f, 10.88f)
                verticalLineToRelative(3.74f)
                close()
                moveToRelative(8f, -10.37f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(12.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.25f)
                horizontalLineToRelative(2f)
                lineToRelative(-3f, -3f)
                close()
            }
        }.build()
        return _TextRotateUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateUp: ImageVector? = null
