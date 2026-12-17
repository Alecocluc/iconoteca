package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LocalParking: ImageVector
    get() {
        if (_LocalParking != null) {
            return _LocalParking!!
        }
        _LocalParking = ImageVector.Builder(
            name = "LocalParking",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(3f)
                curveToRelative(3.31f, 0f, 6f, -2.69f, 6f, -6f)
                reflectiveCurveToRelative(-2.69f, -6f, -6f, -6f)
                close()
                moveToRelative(0.2f, 8f)
                horizontalLineTo(10f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.2f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _LocalParking!!
    }

@Suppress("ObjectPropertyName")
private var _LocalParking: ImageVector? = null
