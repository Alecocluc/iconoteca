package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Timer3Select: ImageVector
    get() {
        if (_Timer3Select != null) {
            return _Timer3Select!!
        }
        _Timer3Select = ImageVector.Builder(
            name = "Timer3Select",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.68f, 1.5f, 1.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.82f, 0f, -1.5f, -0.68f, -1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.82f, 0.68f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(21f)
                close()
                moveTo(4f, 5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineTo(16f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                verticalLineToRelative(-1.9f)
                arcToRelative(2.1f, 2.1f, 0f, false, false, -2.1f, -2.1f)
                arcTo(2.1f, 2.1f, 0f, false, false, 13f, 9.9f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Timer3Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer3Select: ImageVector? = null
