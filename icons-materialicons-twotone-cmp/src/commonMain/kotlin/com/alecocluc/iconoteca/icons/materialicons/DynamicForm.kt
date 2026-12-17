package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DynamicForm: ImageVector
    get() {
        if (_DynamicForm != null) {
            return _DynamicForm!!
        }
        _DynamicForm = ImageVector.Builder(
            name = "DynamicForm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 9f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 9f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 11f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(7f)
                close()
                moveTo(4f, 9f)
                horizontalLineToRelative(7f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(11f, 11f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(7f)
                close()
                moveTo(4f, 18f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(18f, -9f)
                horizontalLineToRelative(-2f)
                lineToRelative(2f, -5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(9f)
                lineToRelative(5f, -11f)
                close()
                moveTo(4.75f, 17.25f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _DynamicForm!!
    }

@Suppress("ObjectPropertyName")
private var _DynamicForm: ImageVector? = null
