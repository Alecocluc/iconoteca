package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarShield24: ImageVector
    get() {
        if (_CalendarShield24 != null) {
            return _CalendarShield24!!
        }
        _CalendarShield24 = ImageVector.Builder(
            name = "CalendarShield24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(6.36f)
                arcToRelative(3.16f, 3.16f, 0f, false, true, -1.5f, -0.72f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.32f)
                arcToRelative(5.89f, 5.89f, 0f, false, false, 0.97f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-3.06f, 16.5f)
                curveToRelative(0.32f, 0.58f, 0.76f, 1.08f, 1.31f, 1.5f)
                curveToRelative(0.52f, 0.4f, 1.15f, 0.73f, 1.87f, 0.98f)
                curveToRelative(0.09f, 0.03f, 0.18f, 0.03f, 0.26f, 0f)
                curveToRelative(2.56f, -0.89f, 3.87f, -2.71f, 3.87f, -5.4f)
                verticalLineTo(14f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.33f)
                arcToRelative(4.21f, 4.21f, 0f, false, true, -2.1f, -0.57f)
                arcToRelative(5.55f, 5.55f, 0f, false, true, -1.22f, -0.98f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.56f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.32f, 1.55f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(2.77f)
                curveToRelative(0.04f, 1.01f, 0.27f, 1.9f, 0.69f, 2.65f)
                close()
                moveToRelative(3.06f, -15f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _CalendarShield24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield24: ImageVector? = null
