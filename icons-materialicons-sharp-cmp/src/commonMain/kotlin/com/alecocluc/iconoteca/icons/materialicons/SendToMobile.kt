package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SendToMobile: ImageVector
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
            ) {
                moveTo(17f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-2f)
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
                close()
            }
        }.build()
        return _SendToMobile!!
    }

@Suppress("ObjectPropertyName")
private var _SendToMobile: ImageVector? = null
