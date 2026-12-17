package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TextRotationNone: ImageVector
    get() {
        if (_TextRotationNone != null) {
            return _TextRotationNone!!
        }
        _TextRotationNone = ImageVector.Builder(
            name = "TextRotationNone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 3f)
                horizontalLineToRelative(-1.5f)
                lineTo(6.5f, 14f)
                horizontalLineToRelative(2.1f)
                lineToRelative(0.9f, -2.2f)
                horizontalLineToRelative(5f)
                lineToRelative(0.9f, 2.2f)
                horizontalLineToRelative(2.1f)
                lineTo(12.75f, 3f)
                close()
                moveToRelative(-2.62f, 7f)
                lineTo(12f, 4.98f)
                lineTo(13.87f, 10f)
                horizontalLineToRelative(-3.74f)
                close()
                moveToRelative(10.37f, 8f)
                lineToRelative(-3f, -3f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12.5f)
                verticalLineToRelative(2f)
                lineToRelative(3f, -3f)
                close()
            }
        }.build()
        return _TextRotationNone!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationNone: ImageVector? = null
