package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DynamicForm: ImageVector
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
                moveToRelative(21.68f, 9.71f)
                lineToRelative(-3.72f, 8.19f)
                curveToRelative(-0.23f, 0.49f, -0.96f, 0.33f, -0.96f, -0.21f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5.76f)
                curveToRelative(0.35f, 0f, 0.6f, 0.36f, 0.46f, 0.69f)
                lineTo(20f, 9f)
                horizontalLineToRelative(1.22f)
                curveToRelative(0.37f, 0f, 0.61f, 0.38f, 0.46f, 0.71f)
                close()
                moveTo(15f, 13f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(-8.75f, 3.5f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveTo(13f, 4f)
                verticalLineToRelative(7f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(9f)
                close()
                moveTo(6.25f, 7.5f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _DynamicForm!!
    }

@Suppress("ObjectPropertyName")
private var _DynamicForm: ImageVector? = null
