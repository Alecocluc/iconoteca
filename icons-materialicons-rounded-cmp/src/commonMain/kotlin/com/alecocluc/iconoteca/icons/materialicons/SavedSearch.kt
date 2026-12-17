package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SavedSearch: ImageVector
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
                curveToRelative(1.13f, -1.55f, 1.63f, -3.58f, 0.98f, -5.74f)
                curveToRelative(-0.68f, -2.23f, -2.57f, -3.98f, -4.85f, -4.44f)
                arcToRelative(6.521f, 6.521f, 0f, false, false, -7.72f, 7.73f)
                curveToRelative(0.46f, 2.29f, 2.21f, 4.18f, 4.44f, 4.85f)
                curveToRelative(2.16f, 0.65f, 4.19f, 0.15f, 5.74f, -0.98f)
                lineToRelative(5.56f, 5.56f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-5.56f, -5.57f)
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
                moveTo(10.29f, 8.44f)
                lineTo(9.5f, 6f)
                lineToRelative(-0.79f, 2.44f)
                horizontalLineTo(6.25f)
                lineToRelative(2.01f, 1.59f)
                lineToRelative(-0.77f, 2.47f)
                lineToRelative(2.01f, -1.53f)
                lineToRelative(2.01f, 1.53f)
                lineToRelative(-0.77f, -2.47f)
                lineToRelative(2.01f, -1.59f)
                close()
            }
        }.build()
        return _SavedSearch!!
    }

@Suppress("ObjectPropertyName")
private var _SavedSearch: ImageVector? = null
