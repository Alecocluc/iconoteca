package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Volcano: ImageVector
    get() {
        if (_Volcano != null) {
            return _Volcano!!
        }
        _Volcano = ImageVector.Builder(
            name = "Volcano",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                horizontalLineToRelative(-7f)
                lineToRelative(-2f, 5f)
                horizontalLineTo(6f)
                lineToRelative(-4f, 9f)
                horizontalLineToRelative(20f)
                close()
                moveToRelative(-5f, -7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3.121f, 4.468f)
                lineTo(18.95f, 2.64f)
                lineToRelative(1.414f, 1.414f)
                lineToRelative(-2.829f, 2.828f)
                close()
                moveTo(7.64f, 4.05f)
                lineToRelative(1.414f, -1.414f)
                lineToRelative(2.828f, 2.829f)
                lineToRelative(-1.414f, 1.414f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
