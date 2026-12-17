package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.InstallMobile: ImageVector
    get() {
        if (_InstallMobile != null) {
            return _InstallMobile!!
        }
        _InstallMobile = ImageVector.Builder(
            name = "InstallMobile",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 20f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
                moveTo(7f, 3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(7f)
                verticalLineTo(4f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineToRelative(7f)
                verticalLineTo(1.01f)
                lineTo(7f, 1f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7.17f)
                lineToRelative(-2.59f, -2.58f)
                lineTo(14f, 8f)
                lineToRelative(-1f, 1f)
                lineToRelative(1f, 1f)
                lineToRelative(4f, 4f)
                lineToRelative(3f, -3f)
                lineToRelative(2f, -2f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-0.59f, 0.59f)
                lineToRelative(-2f, 1.99f)
                close()
            }
        }.build()
        return _InstallMobile!!
    }

@Suppress("ObjectPropertyName")
private var _InstallMobile: ImageVector? = null
