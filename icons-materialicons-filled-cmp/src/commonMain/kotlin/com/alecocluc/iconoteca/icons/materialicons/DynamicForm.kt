package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.DynamicForm: ImageVector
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
            ) {
                moveTo(17f, 20f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                horizontalLineToRelative(7f)
                lineToRelative(-2f, 5f)
                horizontalLineToRelative(2f)
                lineToRelative(-5f, 11f)
                close()
                moveToRelative(-2f, -7f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-8.75f, 2.75f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(13f, 4f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(9f)
                close()
                moveTo(6.25f, 6.75f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _DynamicForm!!
    }

@Suppress("ObjectPropertyName")
private var _DynamicForm: ImageVector? = null
