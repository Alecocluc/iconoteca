package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Hardware: ImageVector
    get() {
        if (_Hardware != null) {
            return _Hardware!!
        }
        _Hardware = ImageVector.Builder(
            name = "Hardware",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.77f, 6f)
                horizontalLineTo(11f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineTo(9f)
                curveToRelative(-0.89f, 0f, -1.68f, 0.39f, -2.23f, 1f)
                close()
                moveTo(11f, 13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 3f)
                lineToRelative(-3f, 3f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                curveTo(6.24f, 3f, 4f, 5.24f, 4f, 8f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(8f)
                lineToRelative(3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-5f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                horizontalLineTo(6.77f)
                curveTo(7.32f, 5.39f, 8.11f, 5f, 9f, 5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _Hardware!!
    }

@Suppress("ObjectPropertyName")
private var _Hardware: ImageVector? = null
