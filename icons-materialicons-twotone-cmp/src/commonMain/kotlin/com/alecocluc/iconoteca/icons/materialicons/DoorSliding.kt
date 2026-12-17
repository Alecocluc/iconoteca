package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DoorSliding: ImageVector
    get() {
        if (_DoorSliding != null) {
            return _DoorSliding!!
        }
        _DoorSliding = ImageVector.Builder(
            name = "DoorSliding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13f, 19f)
                horizontalLineToRelative(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(1f, -8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-8f, 8f)
                horizontalLineToRelative(5f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(2f, -8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-9f, 0f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _DoorSliding!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSliding: ImageVector? = null
