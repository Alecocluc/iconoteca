package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SendToMobile: ImageVector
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
                moveToRelative(18f, 8f)
                lineToRelative(4f, 4f)
                lineToRelative(-4f, 4f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(18.17f, 13f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5.17f)
                lineToRelative(-1.59f, -1.59f)
                lineTo(18f, 8f)
                close()
                moveTo(7f, 1.01f)
                lineTo(17f, 1f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -1.99f, 2f, -1.99f)
                close()
                moveTo(7f, 21f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-1f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                close()
                moveTo(7f, 4f)
                horizontalLineToRelative(10f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _SendToMobile!!
    }

@Suppress("ObjectPropertyName")
private var _SendToMobile: ImageVector? = null
