package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Schema: ImageVector
    get() {
        if (_Schema != null) {
            return _Schema!!
        }
        _Schema = ImageVector.Builder(
            name = "Schema",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(3f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(10f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9f)
                horizontalLineTo(8.5f)
                verticalLineTo(7f)
                horizontalLineTo(11f)
                verticalLineTo(1f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-6f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(11f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                verticalLineTo(9f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(6f, 3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(3f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(10f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Schema!!
    }

@Suppress("ObjectPropertyName")
private var _Schema: ImageVector? = null
