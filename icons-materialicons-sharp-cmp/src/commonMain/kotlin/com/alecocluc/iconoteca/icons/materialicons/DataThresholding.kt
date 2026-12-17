package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DataThresholding: ImageVector
    get() {
        if (_DataThresholding != null) {
            return _DataThresholding!!
        }
        _DataThresholding = ImageVector.Builder(
            name = "DataThresholding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveTo(10.67f, 8.17f)
                lineToRelative(2f, 2f)
                lineToRelative(3.67f, -3.67f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12.67f, 13f)
                lineToRelative(-2f, -2f)
                lineToRelative(-3f, 3f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(4.41f, -4.42f)
                close()
                moveTo(5f, 16f)
                horizontalLineToRelative(1.72f)
                lineTo(5f, 17.72f)
                verticalLineTo(16f)
                close()
                moveToRelative(0.84f, 3f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(1.83f)
                lineToRelative(-3f, 3f)
                horizontalLineTo(5.84f)
                close()
                moveToRelative(3.96f, 0f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(1.62f)
                lineToRelative(-3f, 3f)
                horizontalLineTo(9.8f)
                close()
                moveToRelative(3.73f, 0f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(1.62f)
                lineToRelative(-3f, 3f)
                horizontalLineToRelative(-1.62f)
                close()
                moveTo(19f, 19f)
                horizontalLineToRelative(-1.73f)
                lineTo(19f, 17.27f)
                verticalLineTo(19f)
                close()
            }
        }.build()
        return _DataThresholding!!
    }

@Suppress("ObjectPropertyName")
private var _DataThresholding: ImageVector? = null
