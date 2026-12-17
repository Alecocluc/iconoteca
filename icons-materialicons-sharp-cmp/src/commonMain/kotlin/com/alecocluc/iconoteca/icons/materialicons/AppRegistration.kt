package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AppRegistration: ImageVector
    get() {
        if (_AppRegistration != null) {
            return _AppRegistration!!
        }
        _AppRegistration = ImageVector.Builder(
            name = "AppRegistration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(4f, 16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-5f, 13.86f)
                verticalLineTo(20f)
                horizontalLineToRelative(2.1f)
                lineToRelative(5.98f, -5.97f)
                lineToRelative(-2.12f, -2.12f)
                close()
                moveToRelative(3f, -5.83f)
                verticalLineTo(10f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2.03f)
                close()
                moveToRelative(3.671f, -0.824f)
                lineToRelative(1.415f, -1.414f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(-1.413f, 1.415f)
                close()
            }
        }.build()
        return _AppRegistration!!
    }

@Suppress("ObjectPropertyName")
private var _AppRegistration: ImageVector? = null
