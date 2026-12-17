package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoFood: ImageVector
    get() {
        if (_NoFood != null) {
            return _NoFood!!
        }
        _NoFood = ImageVector.Builder(
            name = "NoFood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.35f, 8.52f)
                lineTo(11f, 5f)
                horizontalLineToRelative(5f)
                verticalLineTo(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                lineToRelative(-1.38f, 13.79f)
                lineTo(11.35f, 8.52f)
                close()
                moveTo(1f, 21f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(13f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(1f)
                close()
                moveToRelative(20.9f, 0.9f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineToRelative(5.7f, 5.7f)
                curveTo(3.28f, 9.87f, 1f, 11.99f, 1f, 15f)
                horizontalLineToRelative(11.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.17f)
                lineToRelative(4.49f, 4.49f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _NoFood!!
    }

@Suppress("ObjectPropertyName")
private var _NoFood: ImageVector? = null
