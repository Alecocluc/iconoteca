package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FormatColorText: ImageVector
    get() {
        if (_FormatColorText != null) {
            return _FormatColorText!!
        }
        _FormatColorText = ImageVector.Builder(
            name = "FormatColorText",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 20f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(3.49f, -3f)
                horizontalLineToRelative(2.42f)
                lineToRelative(1.27f, -3.58f)
                horizontalLineToRelative(5.65f)
                lineTo(16.09f, 17f)
                horizontalLineToRelative(2.42f)
                lineTo(13.25f, 3f)
                horizontalLineToRelative(-2.5f)
                lineTo(5.49f, 17f)
                close()
                moveToRelative(4.42f, -5.61f)
                lineToRelative(2.03f, -5.79f)
                horizontalLineToRelative(0.12f)
                lineToRelative(2.03f, 5.79f)
                horizontalLineTo(9.91f)
                close()
            }
        }.build()
        return _FormatColorText!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorText: ImageVector? = null
