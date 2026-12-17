package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarStar24: ImageVector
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
                moveTo(21f, 8.5f)
                verticalLineToRelative(3.52f)
                arcTo(6.5f, 6.5f, 0f, false, false, 12.02f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveToRelative(-4.02f, 5.55f)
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
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _CalendarStar24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarStar24: ImageVector? = null
