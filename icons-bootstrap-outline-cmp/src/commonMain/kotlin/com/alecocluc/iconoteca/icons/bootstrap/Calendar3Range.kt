package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.Calendar3Range: ImageVector
    get() {
        if (_Calendar3Range != null) {
            return _Calendar3Range!!
        }
        _Calendar3Range = ImageVector.Builder(
            name = "Calendar3Range",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 0f)
                horizontalLineTo(2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                moveTo(1f, 3.857f)
                curveTo(1f, 3.384f, 1.448f, 3f, 2f, 3f)
                horizontalLineToRelative(12f)
                curveToRelative(0.552f, 0f, 1f, 0.384f, 1f, 0.857f)
                verticalLineToRelative(10.286f)
                curveToRelative(0f, 0.473f, -0.448f, 0.857f, -1f, 0.857f)
                horizontalLineTo(2f)
                curveToRelative(-0.552f, 0f, -1f, -0.384f, -1f, -0.857f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(2f, -3f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
            }
        }.build()
        return _Calendar3Range!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar3Range: ImageVector? = null
