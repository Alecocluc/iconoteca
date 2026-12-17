package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewWeek: ImageVector
    get() {
        if (_ViewWeek != null) {
            return _ViewWeek!!
        }
        _ViewWeek = ImageVector.Builder(
            name = "ViewWeek",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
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
                moveTo(8f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(6f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _ViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _ViewWeek: ImageVector? = null
