package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SystemSecurityUpdateGood: ImageVector
    get() {
        if (_SystemSecurityUpdateGood != null) {
            return _SystemSecurityUpdateGood!!
        }
        _SystemSecurityUpdateGood = ImageVector.Builder(
            name = "SystemSecurityUpdateGood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 17f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-1f, -7.95f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-3.54f, 3.54f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(11.05f, 15f)
                lineTo(16f, 10.05f)
                close()
            }
        }.build()
        return _SystemSecurityUpdateGood!!
    }

@Suppress("ObjectPropertyName")
private var _SystemSecurityUpdateGood: ImageVector? = null
