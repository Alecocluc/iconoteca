package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarQuestionMark20: ImageVector
    get() {
        if (_CalendarQuestionMark20 != null) {
            return _CalendarQuestionMark20!!
        }
        _CalendarQuestionMark20 = ImageVector.Builder(
            name = "CalendarQuestionMark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(4.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(0f, 15f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(-0.62f, -2f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 1.24f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -1.24f, 0f)
                close()
                moveToRelative(-1.23f, -3.54f)
                curveToRelative(-0.01f, -1.14f, 0.8f, -1.96f, 1.85f, -1.96f)
                curveToRelative(1.03f, 0f, 1.85f, 0.85f, 1.85f, 1.95f)
                curveToRelative(0f, 0.59f, -0.21f, 0.91f, -0.72f, 1.32f)
                lineToRelative(-0.28f, 0.22f)
                curveToRelative(-0.25f, 0.19f, -0.33f, 0.3f, -0.35f, 0.44f)
                verticalLineToRelative(0.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.09f)
                curveToRelative(0f, -0.57f, 0.21f, -0.88f, 0.72f, -1.29f)
                lineToRelative(0.27f, -0.21f)
                curveToRelative(0.3f, -0.23f, 0.36f, -0.35f, 0.36f, -0.55f)
                curveToRelative(0f, -0.55f, -0.38f, -0.95f, -0.85f, -0.95f)
                curveToRelative(-0.5f, 0f, -0.86f, 0.37f, -0.85f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                close()
            }
        }.build()
        return _CalendarQuestionMark20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarQuestionMark20: ImageVector? = null
