package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Factory: ImageVector
    get() {
        if (_Factory != null) {
            return _Factory!!
        }
        _Factory = ImageVector.Builder(
            name = "Factory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 10f)
                verticalLineToRelative(12f)
                horizontalLineTo(2f)
                verticalLineTo(10f)
                lineToRelative(7f, -3f)
                verticalLineToRelative(2f)
                lineToRelative(5f, -2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-4.8f, -1.5f)
                lineTo(18f, 2f)
                horizontalLineToRelative(3f)
                lineToRelative(0.8f, 6.5f)
                horizontalLineToRelative(-4.6f)
                close()
                moveTo(11f, 18f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(10f, -4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Factory!!
    }

@Suppress("ObjectPropertyName")
private var _Factory: ImageVector? = null
