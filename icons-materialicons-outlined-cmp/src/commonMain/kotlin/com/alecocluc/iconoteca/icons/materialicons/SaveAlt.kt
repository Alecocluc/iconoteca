package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SaveAlt: ImageVector
    get() {
        if (_SaveAlt != null) {
            return _SaveAlt!!
        }
        _SaveAlt = ImageVector.Builder(
            name = "SaveAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12f)
                verticalLineToRelative(7f)
                horizontalLineTo(5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-6f, 0.67f)
                lineToRelative(2.59f, -2.58f)
                lineTo(17f, 11.5f)
                lineToRelative(-5f, 5f)
                lineToRelative(-5f, -5f)
                lineToRelative(1.41f, -1.41f)
                lineTo(11f, 12.67f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(9.67f)
                close()
            }
        }.build()
        return _SaveAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SaveAlt: ImageVector? = null
