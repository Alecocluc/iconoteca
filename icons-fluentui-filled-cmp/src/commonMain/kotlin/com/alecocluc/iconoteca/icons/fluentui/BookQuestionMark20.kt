package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookQuestionMark20: ImageVector
    get() {
        if (_BookQuestionMark20 != null) {
            return _BookQuestionMark20!!
        }
        _BookQuestionMark20 = ImageVector.Builder(
            name = "BookQuestionMark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2.76f, 4.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.37f, 0.14f, -0.87f, 0.54f, -1.28f)
                curveTo(8.45f, 5.29f, 9.09f, 5f, 10f, 5f)
                curveToRelative(0.91f, 0f, 1.55f, 0.29f, 1.96f, 0.72f)
                curveToRelative(0.4f, 0.41f, 0.54f, 0.91f, 0.54f, 1.28f)
                curveToRelative(0f, 1.05f, -0.73f, 1.55f, -1.28f, 1.82f)
                arcToRelative(8f, 8f, 0f, false, true, -0.39f, 0.18f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -0.32f, 0.15f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.25f, 0.13f, -0.43f, 0.24f, -0.53f)
                curveToRelative(0.11f, -0.1f, 0.24f, -0.18f, 0.35f, -0.23f)
                lineToRelative(0.32f, -0.15f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(7f, 7f, 0f, false, false, 0.35f, -0.16f)
                curveToRelative(0.45f, -0.22f, 0.72f, -0.47f, 0.72f, -0.92f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, -0.6f)
                curveToRelative(-0.19f, -0.19f, -0.55f, -0.4f, -1.24f, -0.4f)
                reflectiveCurveToRelative(-1.05f, 0.21f, -1.24f, 0.4f)
                close()
                moveTo(10f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _BookQuestionMark20!!
    }

@Suppress("ObjectPropertyName")
private var _BookQuestionMark20: ImageVector? = null
