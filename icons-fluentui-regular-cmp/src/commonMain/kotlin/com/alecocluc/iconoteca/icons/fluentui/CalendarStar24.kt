package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarStar24: ImageVector
    get() {
        if (_CalendarStar24 != null) {
            return _CalendarStar24!!
        }
        _CalendarStar24 = ImageVector.Builder(
            name = "CalendarStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.25f, -9f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                curveToRelative(-0.46f, -0.3f, -0.97f, -0.53f, -1.5f, -0.7f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.06f)
                curveToRelative(0.18f, 0.53f, 0.42f, 1.04f, 0.71f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-0.77f, 11.05f)
                lineToRelative(-0.04f, 0.1f)
                lineToRelative(-0.55f, 1.78f)
                horizontalLineToRelative(-1.8f)
                curveToRelative(-0.54f, 0f, -0.78f, 0.67f, -0.42f, 1.04f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(1.46f, 1.1f)
                lineToRelative(-0.56f, 1.8f)
                curveToRelative(-0.16f, 0.52f, 0.38f, 0.97f, 0.82f, 0.72f)
                lineToRelative(0.08f, -0.05f)
                lineToRelative(1.46f, -1.1f)
                lineToRelative(1.46f, 1.1f)
                curveToRelative(0.43f, 0.33f, 1f, -0.07f, 0.92f, -0.58f)
                lineToRelative(-0.02f, -0.1f)
                lineToRelative(-0.56f, -1.78f)
                lineToRelative(1.46f, -1.1f)
                curveToRelative(0.43f, -0.33f, 0.25f, -1.02f, -0.25f, -1.1f)
                horizontalLineTo(18.61f)
                lineToRelative(-0.55f, -1.8f)
                arcToRelative(0.58f, 0.58f, 0f, false, false, -1.08f, -0.1f)
                close()
                moveToRelative(0.77f, -9.55f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
            }
        }.build()
        return _CalendarStar24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarStar24: ImageVector? = null
