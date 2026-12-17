package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.InstallDesktop: ImageVector
    get() {
        if (_InstallDesktop != null) {
            return _InstallDesktop!!
        }
        _InstallDesktop = ImageVector.Builder(
            name = "InstallDesktop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14.83f, 9f)
                lineTo(16f, 10.17f)
                close()
                moveTo(4f, 17f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-3.17f)
                lineToRelative(-3f, 3f)
                lineTo(9.17f, 9f)
                lineTo(13f, 5.17f)
                verticalLineTo(5f)
                horizontalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 17f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(9f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-5.17f)
                lineToRelative(-2f, 2f)
                verticalLineTo(17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10.17f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7.17f)
                lineToRelative(-2.59f, -2.58f)
                lineTo(12f, 9f)
                lineToRelative(5f, 5f)
                lineToRelative(5f, -5f)
                lineToRelative(-1.41f, -1.41f)
                close()
            }
        }.build()
        return _InstallDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _InstallDesktop: ImageVector? = null
