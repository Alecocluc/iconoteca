package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Approval: ImageVector
    get() {
        if (_Approval != null) {
            return _Approval!!
        }
        _Approval = ImageVector.Builder(
            name = "Approval",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 14f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-8f)
                horizontalLineTo(4f)
                close()
                moveToRelative(14f, 4f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                close()
                moveTo(12f, 2f)
                curveTo(9.24f, 2f, 7f, 4.24f, 7f, 7f)
                lineToRelative(5f, 7f)
                lineToRelative(5f, -7f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                close()
            }
        }.build()
        return _Approval!!
    }

@Suppress("ObjectPropertyName")
private var _Approval: ImageVector? = null
