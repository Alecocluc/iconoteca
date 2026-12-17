package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarMention20: ImageVector
    get() {
        if (_CalendarMention20 != null) {
            return _CalendarMention20!!
        }
        _CalendarMention20 = ImageVector.Builder(
            name = "CalendarMention20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                verticalLineToRelative(2.34f)
                arcTo(5.99f, 5.99f, 0f, false, false, 9.34f, 17f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(-2.5f, -4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0.5f, 8f)
                arcToRelative(4f, 4f, 0f, true, false, 1.33f, 7.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.34f, 0.95f)
                arcTo(5f, 5f, 0f, true, true, 20f, 15f)
                curveToRelative(0f, 1.45f, -0.9f, 2.44f, -1.97f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.6f, -0.84f)
                curveToRelative(-0.4f, 0.5f, -0.99f, 0.84f, -1.68f, 0.84f)
                curveToRelative(-1.3f, 0f, -2.25f, -1.18f, -2.25f, -2.5f)
                reflectiveCurveToRelative(0.95f, -2.5f, 2.25f, -2.5f)
                curveToRelative(0.48f, 0f, 0.9f, 0.16f, 1.26f, 0.42f)
                arcTo(0.5f, 0.5f, 0f, false, true, 17f, 13f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.62f, 0.16f, 1f, 0.35f, 1.22f)
                curveToRelative(0.18f, 0.2f, 0.4f, 0.29f, 0.62f, 0.28f)
                curveToRelative(0.43f, -0.03f, 1.03f, -0.45f, 1.03f, -1.5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveToRelative(-0.25f, 5.5f)
                curveToRelative(0.63f, 0f, 1.25f, -0.6f, 1.25f, -1.5f)
                reflectiveCurveToRelative(-0.62f, -1.5f, -1.25f, -1.5f)
                reflectiveCurveToRelative(-1.25f, 0.6f, -1.25f, 1.5f)
                reflectiveCurveToRelative(0.62f, 1.5f, 1.25f, 1.5f)
                close()
            }
        }.build()
        return _CalendarMention20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMention20: ImageVector? = null
