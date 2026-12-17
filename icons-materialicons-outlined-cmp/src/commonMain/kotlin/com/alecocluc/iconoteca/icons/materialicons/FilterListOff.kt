package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FilterListOff: ImageVector
    get() {
        if (_FilterListOff != null) {
            return _FilterListOff!!
        }
        _FilterListOff = ImageVector.Builder(
            name = "FilterListOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.83f, 8f)
                horizontalLineTo(21f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                lineToRelative(2f, 2f)
                close()
                moveToRelative(5f, 5f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4.17f)
                lineToRelative(2f, 2f)
                close()
                moveTo(14f, 16.83f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.17f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.17f)
                lineToRelative(-3f, -3f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.17f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(14f, 16.83f)
                close()
            }
        }.build()
        return _FilterListOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterListOff: ImageVector? = null
