package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Inventory2: ImageVector
    get() {
        if (_Inventory2 != null) {
            return _Inventory2!!
        }
        _Inventory2 = ImageVector.Builder(
            name = "Inventory2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 7f)
                horizontalLineToRelative(16f)
                verticalLineTo(3.98f)
                lineTo(4f, 4f)
                close()
                moveToRelative(1f, 13f)
                horizontalLineToRelative(14f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(4f, -8f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3.01f)
                curveToRelative(0f, 0.72f, 0.43f, 1.34f, 1f, 1.69f)
                verticalLineTo(20f)
                curveToRelative(0f, 1.1f, 1.1f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(0.9f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8.7f)
                curveToRelative(0.57f, -0.35f, 1f, -0.97f, 1f, -1.69f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -1f, -2f, -2f, -2f)
                close()
                moveToRelative(-1f, 18f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(11f)
                close()
                moveToRelative(1f, -13f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                lineToRelative(16f, -0.02f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Inventory2!!
    }

@Suppress("ObjectPropertyName")
private var _Inventory2: ImageVector? = null
