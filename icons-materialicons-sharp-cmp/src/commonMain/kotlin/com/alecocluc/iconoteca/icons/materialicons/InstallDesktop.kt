package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.InstallDesktop: ImageVector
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
            ) {
                moveTo(20f, 17f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17f, 14f)
                lineToRelative(5f, -5f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(18f, 10.17f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7.17f)
                lineToRelative(-2.59f, -2.58f)
                lineTo(12f, 9f)
                close()
            }
        }.build()
        return _InstallDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _InstallDesktop: ImageVector? = null
