package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Php: ImageVector
    get() {
        if (_Php != null) {
            return _Php!!
        }
        _Php = ImageVector.Builder(
            name = "Php",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(15f)
                horizontalLineTo(9.5f)
                verticalLineTo(9f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                close()
                moveToRelative(-5f, 1.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.8f, -0.7f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.8f, 0f, 1.5f, 0.7f, 1.5f, 1.5f)
                close()
                moveToRelative(-1.5f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(15f, 0f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.8f, -0.7f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9f)
                horizontalLineTo(20f)
                curveToRelative(0.8f, 0f, 1.5f, 0.7f, 1.5f, 1.5f)
                close()
                moveToRelative(-1.5f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _Php!!
    }

@Suppress("ObjectPropertyName")
private var _Php: ImageVector? = null
