package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AirlineSeatFlat: ImageVector
    get() {
        if (_AirlineSeatFlat != null) {
            return _AirlineSeatFlat!!
        }
        _AirlineSeatFlat = ImageVector.Builder(
            name = "AirlineSeatFlat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 13f)
                arcToRelative(3f, 3f, 0f, false, false, 2.1f, -5.14f)
                curveTo(6.51f, 7.29f, 5.75f, 7f, 5f, 7f)
                arcToRelative(3f, 3f, 0f, false, false, -2.1f, 5.14f)
                curveToRelative(0.59f, 0.57f, 1.35f, 0.86f, 2.1f, 0.86f)
                close()
                moveToRelative(-0.71f, -3.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -0.02f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.01f, 0.02f, 1.41f)
                curveToRelative(-0.2f, 0.2f, -0.45f, 0.31f, -0.72f, 0.31f)
                curveToRelative(-0.26f, 0f, -0.51f, -0.1f, -0.7f, -0.28f)
                curveToRelative(-0.4f, -0.4f, -0.4f, -1.02f, -0.01f, -1.42f)
                close()
                moveTo(18f, 7f)
                horizontalLineTo(9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(-7f, 4f)
                verticalLineTo(9f)
                horizontalLineToRelative(7f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-9f, 5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                close()
            }
        }.build()
        return _AirlineSeatFlat!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlat: ImageVector? = null
