package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Web: ImageVector
    get() {
        if (_Web != null) {
            return _Web!!
        }
        _Web = ImageVector.Builder(
            name = "Web",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                close()
                moveTo(4f, 9f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(18f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(20f, 18f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(9f)
                horizontalLineTo(20f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _Web!!
    }

@Suppress("ObjectPropertyName")
private var _Web: ImageVector? = null
