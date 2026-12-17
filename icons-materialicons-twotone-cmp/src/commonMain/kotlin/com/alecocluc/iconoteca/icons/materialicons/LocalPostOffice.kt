package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocalPostOffice: ImageVector
    get() {
        if (_LocalPostOffice != null) {
            return _LocalPostOffice!!
        }
        _LocalPostOffice = ImageVector.Builder(
            name = "LocalPostOffice",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 11f)
                lineToRelative(8f, -5f)
                horizontalLineTo(4f)
                close()
                moveTo(4f, 8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                lineToRelative(-8f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                lineToRelative(8f, 5f)
                lineToRelative(8f, -5f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(-8f, -7f)
                lineTo(4f, 6f)
                horizontalLineToRelative(16f)
                lineToRelative(-8f, 5f)
                close()
            }
        }.build()
        return _LocalPostOffice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPostOffice: ImageVector? = null
