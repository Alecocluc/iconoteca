package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Stairs: ImageVector
    get() {
        if (_Stairs != null) {
            return _Stairs!!
        }
        _Stairs = ImageVector.Builder(
            name = "Stairs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 5f)
                verticalLineToRelative(14f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                moveToRelative(-1f, 1f)
                horizontalLineToRelative(-4.42f)
                verticalLineToRelative(3.33f)
                horizontalLineTo(11f)
                verticalLineToRelative(3.33f)
                horizontalLineTo(8.42f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.42f)
                verticalLineToRelative(-3.33f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3.33f)
                horizontalLineToRelative(2.58f)
                verticalLineTo(8f)
                horizontalLineTo(18f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5f)
                verticalLineToRelative(14f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                moveToRelative(0f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-1f, 3f)
                horizontalLineToRelative(-4.42f)
                verticalLineToRelative(3.33f)
                horizontalLineTo(11f)
                verticalLineToRelative(3.33f)
                horizontalLineTo(8.42f)
                verticalLineTo(16f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.42f)
                verticalLineToRelative(-3.33f)
                horizontalLineTo(13f)
                verticalLineToRelative(-3.33f)
                horizontalLineToRelative(2.58f)
                verticalLineTo(8f)
                horizontalLineTo(18f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Stairs!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs: ImageVector? = null
