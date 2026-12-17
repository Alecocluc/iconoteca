package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.InstallDesktop: ImageVector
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
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.71f, 13.29f)
                lineTo(21.3f, 9.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, -1.41f)
                lineTo(18f, 10.17f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(6.17f)
                lineToRelative(-1.89f, -1.88f)
                arcTo(0.996f, 0.996f, 0f, true, false, 12.7f, 9.7f)
                lineToRelative(3.59f, 3.59f)
                curveToRelative(0.4f, 0.39f, 1.03f, 0.39f, 1.42f, 0f)
                close()
            }
        }.build()
        return _InstallDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _InstallDesktop: ImageVector? = null
