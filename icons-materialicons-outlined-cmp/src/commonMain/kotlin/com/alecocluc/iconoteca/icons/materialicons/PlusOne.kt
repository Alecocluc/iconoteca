package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PlusOne: ImageVector
    get() {
        if (_PlusOne != null) {
            return _PlusOne!!
        }
        _PlusOne = ImageVector.Builder(
            name = "PlusOne",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(8f)
                close()
                moveToRelative(4.5f, -1.92f)
                verticalLineTo(7.9f)
                lineToRelative(2.5f, -0.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                lineToRelative(-4.5f, 1.08f)
                close()
            }
        }.build()
        return _PlusOne!!
    }

@Suppress("ObjectPropertyName")
private var _PlusOne: ImageVector? = null
