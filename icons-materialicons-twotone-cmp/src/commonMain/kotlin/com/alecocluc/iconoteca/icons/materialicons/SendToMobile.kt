package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SendToMobile: ImageVector
    get() {
        if (_SendToMobile != null) {
            return _SendToMobile!!
        }
        _SendToMobile = ImageVector.Builder(
            name = "SendToMobile",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 12f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(3f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(-5f, 6f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                lineTo(7f, 1.01f)
                curveTo(5.9f, 1.01f, 5f, 1.9f, 5f, 3f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                close()
                moveTo(7f, 3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                close()
                moveToRelative(10f, 18f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _SendToMobile!!
    }

@Suppress("ObjectPropertyName")
private var _SendToMobile: ImageVector? = null
