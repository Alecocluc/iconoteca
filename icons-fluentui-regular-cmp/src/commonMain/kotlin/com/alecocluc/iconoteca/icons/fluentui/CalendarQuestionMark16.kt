package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarQuestionMark16: ImageVector
    get() {
        if (_CalendarQuestionMark16 != null) {
            return _CalendarQuestionMark16!!
        }
        _CalendarQuestionMark16 = ImageVector.Builder(
            name = "CalendarQuestionMark16",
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
                moveToRelative(4.5f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.5f, 1.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
                moveToRelative(0f, -4.88f)
                curveToRelative(-1.05f, 0f, -1.86f, 0.82f, -1.85f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, -0.01f)
                curveToRelative(0f, -0.58f, 0.36f, -0.95f, 0.85f, -0.95f)
                curveToRelative(0.47f, 0f, 0.85f, 0.4f, 0.85f, 0.95f)
                curveToRelative(0f, 0.2f, -0.07f, 0.32f, -0.36f, 0.55f)
                lineToRelative(-0.27f, 0.21f)
                curveToRelative(-0.51f, 0.4f, -0.72f, 0.72f, -0.72f, 1.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.09f)
                verticalLineToRelative(-0.16f)
                curveToRelative(0.02f, -0.14f, 0.1f, -0.25f, 0.35f, -0.44f)
                lineToRelative(0.28f, -0.22f)
                curveToRelative(0.5f, -0.4f, 0.72f, -0.73f, 0.72f, -1.32f)
                curveToRelative(0f, -1.1f, -0.82f, -1.95f, -1.85f, -1.95f)
                close()
            }
        }.build()
        return _CalendarQuestionMark16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarQuestionMark16: ImageVector? = null
