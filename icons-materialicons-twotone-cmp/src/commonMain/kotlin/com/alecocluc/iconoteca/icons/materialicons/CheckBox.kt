package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.CheckBox: ImageVector
    get() {
        if (_CheckBox != null) {
            return _CheckBox!!
        }
        _CheckBox = ImageVector.Builder(
            name = "CheckBox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 19f)
                horizontalLineToRelative(14f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(2.41f, -7.4f)
                lineToRelative(2.58f, 2.58f)
                lineToRelative(6.59f, -6.59f)
                lineTo(17.99f, 9f)
                lineToRelative(-8f, 8f)
                lineTo(6f, 13.01f)
                lineToRelative(1.41f, -1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(14f)
                close()
                moveTo(17.99f, 9f)
                lineToRelative(-1.41f, -1.42f)
                lineToRelative(-6.59f, 6.59f)
                lineToRelative(-2.58f, -2.57f)
                lineToRelative(-1.42f, 1.41f)
                lineToRelative(4f, 3.99f)
                close()
            }
        }.build()
        return _CheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _CheckBox: ImageVector? = null
