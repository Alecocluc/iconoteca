package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Web: ImageVector
    get() {
        if (_Web != null) {
            return _Web!!
        }
        _Web = ImageVector.Builder(
            name = "Web",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 9f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(18f)
                horizontalLineTo(4f)
                close()
                moveTo(16.5f, 9f)
                horizontalLineTo(20f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-3.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-5.5f, 14f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(10.5f)
                verticalLineTo(18f)
                close()
                moveToRelative(0f, -5.5f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                horizontalLineToRelative(10.5f)
                verticalLineToRelative(3.5f)
                close()
                moveTo(20f, 18f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(9f)
                horizontalLineTo(20f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _Web!!
    }

@Suppress("ObjectPropertyName")
private var _Web: ImageVector? = null
