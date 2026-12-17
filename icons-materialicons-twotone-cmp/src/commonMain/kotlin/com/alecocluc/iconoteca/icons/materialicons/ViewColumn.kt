package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ViewColumn: ImageVector
    get() {
        if (_ViewColumn != null) {
            return _ViewColumn!!
        }
        _ViewColumn = ImageVector.Builder(
            name = "ViewColumn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8.33f, 17f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(5.34f, 0f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(10f)
                close()
                moveTo(19f, 17f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineTo(19f)
                verticalLineToRelative(10f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(18f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(5.33f, 12f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(5.34f, 0f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(10f)
                close()
                moveTo(19f, 17f)
                horizontalLineToRelative(-3.33f)
                verticalLineTo(7f)
                horizontalLineTo(19f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _ViewColumn!!
    }

@Suppress("ObjectPropertyName")
private var _ViewColumn: ImageVector? = null
