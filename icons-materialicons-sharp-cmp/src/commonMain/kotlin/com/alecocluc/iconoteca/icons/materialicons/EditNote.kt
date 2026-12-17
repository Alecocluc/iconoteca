package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.EditNote: ImageVector
    get() {
        if (_EditNote != null) {
            return _EditNote!!
        }
        _EditNote = ImageVector.Builder(
            name = "EditNote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(11f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(15.01f, -3.13f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-2.12f, -2.12f)
                close()
                moveToRelative(-0.71f, 0.71f)
                lineToRelative(-5.3f, 5.3f)
                verticalLineTo(21f)
                horizontalLineToRelative(2.12f)
                lineToRelative(5.3f, -5.3f)
                lineToRelative(-2.12f, -2.12f)
                close()
            }
        }.build()
        return _EditNote!!
    }

@Suppress("ObjectPropertyName")
private var _EditNote: ImageVector? = null
