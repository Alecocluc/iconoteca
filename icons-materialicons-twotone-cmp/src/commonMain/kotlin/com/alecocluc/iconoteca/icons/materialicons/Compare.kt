package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Compare: ImageVector
    get() {
        if (_Compare != null) {
            return _Compare!!
        }
        _Compare = ImageVector.Builder(
            name = "Compare",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(7f)
                lineToRelative(5f, 6f)
                close()
                moveToRelative(-9f, 13f)
                verticalLineToRelative(-6f)
                lineToRelative(-5f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(13f)
                lineToRelative(-5f, -6f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-7f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                close()
                moveToRelative(-2f, 17f)
                horizontalLineTo(5f)
                lineToRelative(5f, -6f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _Compare!!
    }

@Suppress("ObjectPropertyName")
private var _Compare: ImageVector? = null
