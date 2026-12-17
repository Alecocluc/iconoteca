package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PauseCircleFilled: ImageVector
    get() {
        if (_PauseCircleFilled != null) {
            return _PauseCircleFilled!!
        }
        _PauseCircleFilled = ImageVector.Builder(
            name = "PauseCircleFilled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(-1f, 14f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _PauseCircleFilled!!
    }

@Suppress("ObjectPropertyName")
private var _PauseCircleFilled: ImageVector? = null
