package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ZoomOutMap: ImageVector
    get() {
        if (_ZoomOutMap != null) {
            return _ZoomOutMap!!
        }
        _ZoomOutMap = ImageVector.Builder(
            name = "ZoomOutMap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15f, 3f)
                lineToRelative(2.3f, 2.3f)
                lineToRelative(-2.89f, 2.87f)
                lineToRelative(1.42f, 1.42f)
                lineTo(18.7f, 6.7f)
                lineTo(21f, 9f)
                verticalLineTo(3f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(3f, 9f)
                lineToRelative(2.3f, -2.3f)
                lineToRelative(2.87f, 2.89f)
                lineToRelative(1.42f, -1.42f)
                lineTo(6.7f, 5.3f)
                lineTo(9f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(6f, 12f)
                lineToRelative(-2.3f, -2.3f)
                lineToRelative(2.89f, -2.87f)
                lineToRelative(-1.42f, -1.42f)
                lineTo(5.3f, 17.3f)
                lineTo(3f, 15f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(12f, -6f)
                lineToRelative(-2.3f, 2.3f)
                lineToRelative(-2.87f, -2.89f)
                lineToRelative(-1.42f, 1.42f)
                lineToRelative(2.89f, 2.87f)
                lineTo(15f, 21f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ZoomOutMap!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomOutMap: ImageVector? = null
