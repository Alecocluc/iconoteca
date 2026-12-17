package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DoubleArrow: ImageVector
    get() {
        if (_DoubleArrow != null) {
            return _DoubleArrow!!
        }
        _DoubleArrow = ImageVector.Builder(
            name = "DoubleArrow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 5f)
                horizontalLineTo(11f)
                lineToRelative(5f, 7f)
                lineToRelative(-5f, 7f)
                horizontalLineToRelative(4.5f)
                lineToRelative(5f, -7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 5f)
                horizontalLineTo(4f)
                lineToRelative(5f, 7f)
                lineToRelative(-5f, 7f)
                horizontalLineToRelative(4.5f)
                lineToRelative(5f, -7f)
                close()
            }
        }.build()
        return _DoubleArrow!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleArrow: ImageVector? = null
