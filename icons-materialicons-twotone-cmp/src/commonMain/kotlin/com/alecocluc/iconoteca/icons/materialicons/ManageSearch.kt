package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ManageSearch: ImageVector
    get() {
        if (_ManageSearch != null) {
            return _ManageSearch!!
        }
        _ManageSearch = ImageVector.Builder(
            name = "ManageSearch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 12f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(16.17f, 1.75f)
                curveToRelative(0.52f, -0.79f, 0.83f, -1.73f, 0.83f, -2.75f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                reflectiveCurveToRelative(-5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                curveToRelative(1.02f, 0f, 1.96f, -0.31f, 2.76f, -0.83f)
                lineTo(20.59f, 19f)
                lineTo(22f, 17.59f)
                lineToRelative(-3.83f, -3.84f)
                close()
                moveTo(14f, 14f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                close()
                moveTo(2f, 7f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, 10f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _ManageSearch!!
    }

@Suppress("ObjectPropertyName")
private var _ManageSearch: ImageVector? = null
