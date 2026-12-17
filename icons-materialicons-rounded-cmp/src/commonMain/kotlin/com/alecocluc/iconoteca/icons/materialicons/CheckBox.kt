package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CheckBox: ImageVector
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
                moveToRelative(-8.29f, 13.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineTo(5.71f, 12.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineTo(10f, 14.17f)
                lineToRelative(6.88f, -6.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-7.58f, 7.59f)
                close()
            }
        }.build()
        return _CheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _CheckBox: ImageVector? = null
