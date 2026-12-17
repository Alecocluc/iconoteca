package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.TextRotateUp: ImageVector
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
                moveToRelative(18f, 4f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(-6.2f, 11.5f)
                verticalLineToRelative(-5f)
                lineToRelative(2.2f, -0.9f)
                verticalLineTo(7.5f)
                lineTo(3f, 12.25f)
                verticalLineToRelative(1.5f)
                lineToRelative(11f, 4.75f)
                verticalLineToRelative(-2.1f)
                lineToRelative(-2.2f, -0.9f)
                close()
                moveTo(4.98f, 13f)
                lineTo(10f, 11.13f)
                verticalLineToRelative(3.74f)
                lineTo(4.98f, 13f)
                close()
            }
        }.build()
        return _TextRotateUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateUp: ImageVector? = null
