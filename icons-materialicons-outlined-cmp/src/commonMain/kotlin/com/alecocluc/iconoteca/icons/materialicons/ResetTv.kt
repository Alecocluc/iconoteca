package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ResetTv: ImageVector
    get() {
        if (_ResetTv != null) {
            return _ResetTv!!
        }
        _ResetTv = ImageVector.Builder(
            name = "ResetTv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 8f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                verticalLineToRelative(-5f)
                horizontalLineTo(22f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-7.17f)
                lineToRelative(1.83f, -1.83f)
                lineToRelative(-1.41f, -1.41f)
                curveTo(9.69f, 10.31f, 10.88f, 9.12f, 9f, 11f)
                lineToRelative(4.24f, 4.24f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12.83f, 12f)
                horizontalLineTo(20f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _ResetTv!!
    }

@Suppress("ObjectPropertyName")
private var _ResetTv: ImageVector? = null
