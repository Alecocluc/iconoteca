package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.CellWifi: ImageVector
    get() {
        if (_CellWifi != null) {
            return _CellWifi!!
        }
        _CellWifi = ImageVector.Builder(
            name = "CellWifi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 9.98f)
                lineTo(6f, 22f)
                horizontalLineToRelative(16f)
                verticalLineTo(5.97f)
                lineToRelative(-4f, 4.01f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-7.22f)
                lineToRelative(2f, -2f)
                verticalLineTo(20f)
                close()
                moveTo(5.22f, 7.22f)
                lineTo(3.93f, 5.93f)
                curveToRelative(3.9f, -3.91f, 10.24f, -3.91f, 14.15f, 0f)
                lineToRelative(-1.29f, 1.29f)
                curveToRelative(-3.19f, -3.19f, -8.38f, -3.19f, -11.57f, 0f)
                close()
                moveToRelative(7.71f, 3.85f)
                lineTo(11f, 13f)
                lineToRelative(-1.93f, -1.93f)
                arcToRelative(2.74f, 2.74f, 0f, false, true, 3.86f, 0f)
                close()
                moveToRelative(1.29f, -1.28f)
                curveToRelative(-1.78f, -1.77f, -4.66f, -1.77f, -6.43f, 0f)
                lineTo(6.5f, 8.5f)
                arcToRelative(6.374f, 6.374f, 0f, false, true, 9f, 0f)
                lineToRelative(-1.28f, 1.29f)
                close()
            }
        }.build()
        return _CellWifi!!
    }

@Suppress("ObjectPropertyName")
private var _CellWifi: ImageVector? = null
