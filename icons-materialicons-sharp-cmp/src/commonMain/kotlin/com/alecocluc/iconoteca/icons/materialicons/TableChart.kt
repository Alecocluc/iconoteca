package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.TableChart: ImageVector
    get() {
        if (_TableChart != null) {
            return _TableChart!!
        }
        _TableChart = ImageVector.Builder(
            name = "TableChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 10.02f)
                horizontalLineToRelative(5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-5f)
                verticalLineTo(10.02f)
                close()
                moveTo(17f, 21f)
                horizontalLineToRelative(5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(5f, -18f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(19f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 21f)
                horizontalLineToRelative(5f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _TableChart!!
    }

@Suppress("ObjectPropertyName")
private var _TableChart: ImageVector? = null
