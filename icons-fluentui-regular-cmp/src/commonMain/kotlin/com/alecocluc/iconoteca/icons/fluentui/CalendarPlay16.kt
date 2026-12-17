package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarPlay16: ImageVector
    get() {
        if (_CalendarPlay16 != null) {
            return _CalendarPlay16!!
        }
        _CalendarPlay16 = ImageVector.Builder(
            name = "CalendarPlay16",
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
                moveToRelative(0f, 13f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.74f, -6.55f)
                curveToRelative(0.1f, 0f, 0.18f, 0.03f, 0.26f, 0.08f)
                lineToRelative(2.3f, 1.51f)
                curveToRelative(0.07f, 0.05f, 0.12f, 0.1f, 0.16f, 0.18f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.03f, 0.54f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, -0.13f, 0.13f)
                lineToRelative(-2.3f, 1.57f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.12f, 0.06f)
                arcToRelative(0.45f, 0.45f, 0f, false, true, -0.32f, -0.02f)
                arcToRelative(0.57f, 0.57f, 0f, false, true, -0.16f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, -0.36f)
                verticalLineTo(9.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.3f, -0.46f)
                arcToRelative(0.44f, 0.44f, 0f, false, true, 0.18f, -0.05f)
                close()
            }
        }.build()
        return _CalendarPlay16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPlay16: ImageVector? = null
