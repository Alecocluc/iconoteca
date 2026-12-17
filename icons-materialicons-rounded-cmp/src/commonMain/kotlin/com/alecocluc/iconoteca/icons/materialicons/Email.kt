package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Email: ImageVector
    get() {
        if (_Email != null) {
            return _Email!!
        }
        _Email = ImageVector.Builder(
            name = "Email",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-0.4f, 4.25f)
                lineToRelative(-7.07f, 4.42f)
                curveToRelative(-0.32f, 0.2f, -0.74f, 0.2f, -1.06f, 0f)
                lineTo(4.4f, 8.25f)
                arcToRelative(0.85f, 0.85f, 0f, true, true, 0.9f, -1.44f)
                lineTo(12f, 11f)
                lineToRelative(6.7f, -4.19f)
                arcToRelative(0.85f, 0.85f, 0f, true, true, 0.9f, 1.44f)
                close()
            }
        }.build()
        return _Email!!
    }

@Suppress("ObjectPropertyName")
private var _Email: ImageVector? = null
