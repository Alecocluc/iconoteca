package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Woman: ImageVector
    get() {
        if (_Woman != null) {
            return _Woman!!
        }
        _Woman = ImageVector.Builder(
            name = "Woman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.94f, 8.31f)
                curveTo(13.62f, 7.52f, 12.85f, 7f, 12f, 7f)
                reflectiveCurveToRelative(-1.62f, 0.52f, -1.94f, 1.31f)
                lineTo(7f, 16f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(3f)
                lineToRelative(-3.06f, -7.69f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
        }.build()
        return _Woman!!
    }

@Suppress("ObjectPropertyName")
private var _Woman: ImageVector? = null
