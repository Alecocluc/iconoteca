package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.OutlinedFlag: ImageVector
    get() {
        if (_OutlinedFlag != null) {
            return _OutlinedFlag!!
        }
        _OutlinedFlag = ImageVector.Builder(
            name = "OutlinedFlag",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14f, 6f)
                lineToRelative(-1f, -2f)
                horizontalLineTo(5f)
                verticalLineToRelative(17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(5f)
                lineToRelative(1f, 2f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(4f, 8f)
                horizontalLineToRelative(-4f)
                lineToRelative(-1f, -2f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                lineToRelative(1f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _OutlinedFlag!!
    }

@Suppress("ObjectPropertyName")
private var _OutlinedFlag: ImageVector? = null
