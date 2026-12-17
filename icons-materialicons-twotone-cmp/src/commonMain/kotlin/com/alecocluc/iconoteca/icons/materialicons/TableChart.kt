package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TableChart: ImageVector
    get() {
        if (_TableChart != null) {
            return _TableChart!!
        }
        _TableChart = ImageVector.Builder(
            name = "TableChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-7f, 0f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-5f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(15f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(8f, 19f)
                horizontalLineTo(5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(0f, -11f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _TableChart!!
    }

@Suppress("ObjectPropertyName")
private var _TableChart: ImageVector? = null
