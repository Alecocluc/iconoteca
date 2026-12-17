package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TableRows: ImageVector
    get() {
        if (_TableRows != null) {
            return _TableRows!!
        }
        _TableRows = ImageVector.Builder(
            name = "TableRows",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _TableRows!!
    }

@Suppress("ObjectPropertyName")
private var _TableRows: ImageVector? = null
