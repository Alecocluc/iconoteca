package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Update: ImageVector
    get() {
        if (_Update != null) {
            return _Update!!
        }
        _Update = ImageVector.Builder(
            name = "Update",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8f)
                verticalLineToRelative(5f)
                lineToRelative(4.25f, 2.52f)
                lineToRelative(0.77f, -1.28f)
                lineToRelative(-3.52f, -2.09f)
                verticalLineTo(8f)
                horizontalLineTo(11f)
                close()
                moveToRelative(10f, 2f)
                verticalLineTo(3f)
                lineToRelative(-2.64f, 2.64f)
                arcTo(8.937f, 8.937f, 0f, false, false, 12f, 3f)
                arcToRelative(9f, 9f, 0f, true, false, 9f, 9f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 3.86f, -3.14f, 7f, -7f, 7f)
                reflectiveCurveToRelative(-7f, -3.14f, -7f, -7f)
                reflectiveCurveToRelative(3.14f, -7f, 7f, -7f)
                curveToRelative(1.93f, 0f, 3.68f, 0.79f, 4.95f, 2.05f)
                lineTo(14f, 10f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _Update!!
    }

@Suppress("ObjectPropertyName")
private var _Update: ImageVector? = null
