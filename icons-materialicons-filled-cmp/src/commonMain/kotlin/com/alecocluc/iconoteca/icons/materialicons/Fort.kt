package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Fort: ImageVector
    get() {
        if (_Fort != null) {
            return _Fort!!
        }
        _Fort = ImageVector.Builder(
            name = "Fort",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                verticalLineTo(9f)
                lineToRelative(2f, -2f)
                verticalLineTo(3f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(3f)
                horizontalLineTo(1f)
                verticalLineToRelative(4f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(6f)
                lineToRelative(-2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-4f)
                lineToRelative(-2f, -2f)
                verticalLineTo(9f)
                lineToRelative(2f, -2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Fort!!
    }

@Suppress("ObjectPropertyName")
private var _Fort: ImageVector? = null
