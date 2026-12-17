package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Forest: ImageVector
    get() {
        if (_Forest != null) {
            return _Forest!!
        }
        _Forest = ImageVector.Builder(
            name = "Forest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 12f)
                lineTo(9f, 2f)
                lineTo(2f, 12f)
                horizontalLineToRelative(1.86f)
                lineTo(0f, 18f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(7f)
                lineToRelative(-3.86f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.14f, 12f)
                horizontalLineTo(22f)
                lineTo(15f, 2f)
                lineToRelative(-2.39f, 3.41f)
                lineTo(17.92f, 13f)
                horizontalLineToRelative(-1.95f)
                lineToRelative(3.22f, 5f)
                horizontalLineTo(24f)
                close()
                moveTo(13f, 19f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Forest!!
    }

@Suppress("ObjectPropertyName")
private var _Forest: ImageVector? = null
