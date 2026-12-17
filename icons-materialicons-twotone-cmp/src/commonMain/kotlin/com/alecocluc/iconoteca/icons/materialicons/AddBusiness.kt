package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddBusiness: ImageVector
    get() {
        if (_AddBusiness != null) {
            return _AddBusiness!!
        }
        _AddBusiness = ImageVector.Builder(
            name = "AddBusiness",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15.36f, 9f)
                horizontalLineTo(3.64f)
                lineToRelative(-0.6f, 3f)
                horizontalLineToRelative(12.92f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(13f, 13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2f)
                lineToRelative(-1f, -5f)
                horizontalLineTo(2f)
                lineToRelative(-1f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-6f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-5.96f, -6f)
                lineToRelative(0.6f, -3f)
                horizontalLineToRelative(11.72f)
                lineToRelative(0.6f, 3f)
                horizontalLineTo(3.04f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 18f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _AddBusiness!!
    }

@Suppress("ObjectPropertyName")
private var _AddBusiness: ImageVector? = null
