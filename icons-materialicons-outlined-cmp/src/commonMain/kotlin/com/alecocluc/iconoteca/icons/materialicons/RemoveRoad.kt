package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RemoveRoad: ImageVector
    get() {
        if (_RemoveRoad != null) {
            return _RemoveRoad!!
        }
        _RemoveRoad = ImageVector.Builder(
            name = "RemoveRoad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(4f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(16f)
                horizontalLineTo(4f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(11.5f, 0.41f)
                lineTo(21.09f, 15f)
                lineTo(19f, 17.09f)
                lineTo(16.91f, 15f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(2.09f, 2.09f)
                lineToRelative(-2.09f, 2.09f)
                lineTo(16.91f, 22f)
                lineTo(19f, 19.91f)
                lineTo(21.09f, 22f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-2.09f, -2.09f)
                close()
            }
        }.build()
        return _RemoveRoad!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveRoad: ImageVector? = null
