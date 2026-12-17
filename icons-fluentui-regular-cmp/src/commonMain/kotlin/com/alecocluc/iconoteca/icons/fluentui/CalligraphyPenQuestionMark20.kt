package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalligraphyPenQuestionMark20: ImageVector
    get() {
        if (_CalligraphyPenQuestionMark20 != null) {
            return _CalligraphyPenQuestionMark20!!
        }
        _CalligraphyPenQuestionMark20 = ImageVector.Builder(
            name = "CalligraphyPenQuestionMark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-4.5f, 1.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0f, -1.25f)
                close()
                moveToRelative(0f, -4.88f)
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
                curveToRelative(-0.01f, -1.13f, 0.8f, -1.95f, 1.85f, -1.95f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.85f, 10.99f)
                arcToRelative(5.64f, 5.64f, 0f, false, true, -1.09f, -0.04f)
                lineToRelative(-3.26f, 5.56f)
                verticalLineToRelative(-5.64f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(5.64f)
                lineToRelative(-3.28f, -5.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.07f, -1.4f)
                lineTo(7.82f, 6f)
                horizontalLineToRelative(1.2f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveTo(5f, 5.33f, 5.67f, 6f, 6.5f, 6f)
                horizontalLineToRelative(0.21f)
                lineTo(5.25f, 9.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.1f, 2.33f)
                lineToRelative(3.47f, 5.91f)
                arcToRelative(1.37f, 1.37f, 0f, false, false, 2.36f, 0f)
                lineToRelative(3.47f, -5.9f)
                curveToRelative(0.08f, -0.14f, 0.14f, -0.28f, 0.2f, -0.43f)
                close()
            }
        }.build()
        return _CalligraphyPenQuestionMark20!!
    }

@Suppress("ObjectPropertyName")
private var _CalligraphyPenQuestionMark20: ImageVector? = null
