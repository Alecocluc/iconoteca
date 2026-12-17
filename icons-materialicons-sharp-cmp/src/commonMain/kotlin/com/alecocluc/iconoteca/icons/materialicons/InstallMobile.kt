package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.InstallMobile: ImageVector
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
                verticalLineTo(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(-2f)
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
