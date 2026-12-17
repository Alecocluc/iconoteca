package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarMention16: ImageVector
    get() {
        if (_CalendarMention16 != null) {
            return _CalendarMention16!!
        }
        _CalendarMention16 = ImageVector.Builder(
            name = "CalendarMention16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(2.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-1f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 4.5f, -4.5f)
                verticalLineToRelative(0.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.17f, 1.03f)
                curveToRelative(-0.4f, 0.44f, -0.96f, 0.72f, -1.58f, 0.72f)
                curveTo(10.01f, 14f, 9f, 12.88f, 9f, 11.5f)
                reflectiveCurveTo(10f, 9f, 11.25f, 9f)
                curveToRelative(0.46f, 0f, 0.9f, 0.16f, 1.26f, 0.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.99f, 0.07f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                arcTo(3.5f, 3.5f, 0f, false, false, 11.5f, 8f)
                close()
                moveToRelative(-0.25f, 5f)
                curveToRelative(0.6f, 0f, 1.25f, -0.57f, 1.25f, -1.5f)
                reflectiveCurveToRelative(-0.66f, -1.5f, -1.25f, -1.5f)
                curveToRelative(-0.6f, 0f, -1.25f, 0.57f, -1.25f, 1.5f)
                reflectiveCurveToRelative(0.66f, 1.5f, 1.25f, 1.5f)
                close()
            }
        }.build()
        return _CalendarMention16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMention16: ImageVector? = null
