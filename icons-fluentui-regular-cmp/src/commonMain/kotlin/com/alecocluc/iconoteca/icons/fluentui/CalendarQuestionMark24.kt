package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarQuestionMark24: ImageVector
    get() {
        if (_CalendarQuestionMark24 != null) {
            return _CalendarQuestionMark24!!
        }
        _CalendarQuestionMark24 = ImageVector.Builder(
            name = "CalendarQuestionMark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(5.77f)
                curveToRelative(-0.3f, -0.46f, -0.53f, -0.97f, -0.7f, -1.5f)
                horizontalLineTo(6.24f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2.81f)
                curveToRelative(0.53f, 0.18f, 1.04f, 0.42f, 1.5f, 0.71f)
                verticalLineTo(6.25f)
                close()
                moveTo(6.25f, 4.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-6.12f, 2.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 1.24f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -1.24f, 0f)
                close()
                moveToRelative(-1.23f, -4.55f)
                curveToRelative(-0.01f, -1.14f, 0.8f, -1.96f, 1.85f, -1.96f)
                curveToRelative(1.03f, 0f, 1.85f, 0.85f, 1.85f, 1.95f)
                curveToRelative(0f, 0.51f, -0.15f, 0.85f, -0.52f, 1.3f)
                lineToRelative(-0.14f, 0.15f)
                lineToRelative(-0.27f, 0.3f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-0.08f, 0.11f)
                curveToRelative(-0.18f, 0.23f, -0.24f, 0.39f, -0.24f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                curveToRelative(0f, -0.53f, 0.15f, -0.86f, 0.53f, -1.32f)
                lineToRelative(0.14f, -0.16f)
                lineToRelative(0.27f, -0.29f)
                lineToRelative(0.1f, -0.1f)
                lineToRelative(0.09f, -0.12f)
                curveToRelative(0.17f, -0.22f, 0.22f, -0.37f, 0.22f, -0.57f)
                curveToRelative(0f, -0.55f, -0.38f, -0.95f, -0.85f, -0.95f)
                curveToRelative(-0.5f, 0f, -0.86f, 0.37f, -0.85f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                close()
            }
        }.build()
        return _CalendarQuestionMark24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarQuestionMark24: ImageVector? = null
