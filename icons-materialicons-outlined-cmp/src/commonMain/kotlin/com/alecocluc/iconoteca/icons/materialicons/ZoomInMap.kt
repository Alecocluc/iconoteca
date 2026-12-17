package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ZoomInMap: ImageVector
    get() {
        if (_ZoomInMap != null) {
            return _ZoomInMap!!
        }
        _ZoomInMap = ImageVector.Builder(
            name = "ZoomInMap",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 9f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.59f)
                lineTo(3.91f, 2.5f)
                lineTo(2.5f, 3.91f)
                lineTo(5.59f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(12f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.59f)
                lineToRelative(3.09f, -3.09f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(17f, 5.59f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
                moveTo(3f, 15f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.59f)
                lineTo(2.5f, 20.09f)
                lineToRelative(1.41f, 1.41f)
                lineTo(7f, 18.41f)
                verticalLineTo(21f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(12f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.59f)
                lineToRelative(3.09f, 3.09f)
                lineToRelative(1.41f, -1.41f)
                lineTo(18.41f, 17f)
                horizontalLineTo(21f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ZoomInMap!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomInMap: ImageVector? = null
