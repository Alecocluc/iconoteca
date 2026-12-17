package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SavedSearch: ImageVector
    get() {
        if (_SavedSearch != null) {
            return _SavedSearch!!
        }
        _SavedSearch = ImageVector.Builder(
            name = "SavedSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.73f, 13.31f)
                arcTo(6.388f, 6.388f, 0f, false, false, 16f, 9.5f)
                arcTo(6.5f, 6.5f, 0f, true, false, 9.5f, 16f)
                curveToRelative(1.43f, 0f, 2.74f, -0.48f, 3.81f, -1.27f)
                lineTo(19.59f, 21f)
                lineTo(21f, 19.59f)
                lineToRelative(-6.27f, -6.28f)
                close()
                moveTo(9.5f, 14f)
                curveTo(7.01f, 14f, 5f, 11.99f, 5f, 9.5f)
                reflectiveCurveTo(7.01f, 5f, 9.5f, 5f)
                reflectiveCurveTo(14f, 7.01f, 14f, 9.5f)
                reflectiveCurveTo(11.99f, 14f, 9.5f, 14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.5f, 6f)
                lineToRelative(-0.79f, 2.44f)
                horizontalLineTo(6.25f)
                lineToRelative(2.01f, 1.59f)
                lineToRelative(-0.77f, 2.47f)
                lineToRelative(2.01f, -1.53f)
                lineToRelative(2.01f, 1.53f)
                lineToRelative(-0.77f, -2.47f)
                lineToRelative(2.01f, -1.59f)
                horizontalLineToRelative(-2.46f)
                close()
            }
        }.build()
        return _SavedSearch!!
    }

@Suppress("ObjectPropertyName")
private var _SavedSearch: ImageVector? = null
