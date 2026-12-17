package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.InstallMobile: ImageVector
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
                moveToRelative(18f, 14f)
                lineToRelative(5f, -5f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(19f, 10.17f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(7.17f)
                lineToRelative(-2.59f, -2.58f)
                lineTo(13f, 9f)
                close()
            }
        }.build()
        return _InstallMobile!!
    }

@Suppress("ObjectPropertyName")
private var _InstallMobile: ImageVector? = null
