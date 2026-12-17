package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LineWeight: ImageVector
    get() {
        if (_LineWeight != null) {
            return _LineWeight!!
        }
        _LineWeight = ImageVector.Builder(
            name = "LineWeight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-3f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, -9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(18f)
                verticalLineTo(4f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LineWeight!!
    }

@Suppress("ObjectPropertyName")
private var _LineWeight: ImageVector? = null
