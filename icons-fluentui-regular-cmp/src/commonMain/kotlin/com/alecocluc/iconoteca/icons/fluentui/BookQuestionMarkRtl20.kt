package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookQuestionMarkRtl20: ImageVector
    get() {
        if (_BookQuestionMarkRtl20 != null) {
            return _BookQuestionMarkRtl20!!
        }
        _BookQuestionMarkRtl20 = ImageVector.Builder(
            name = "BookQuestionMarkRtl20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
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
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(10f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-2.76f, 3.4f)
                curveToRelative(0.2f, 0.22f, 0.26f, 0.47f, 0.26f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.37f, -0.14f, -0.87f, -0.54f, -1.28f)
                curveTo(11.55f, 5.29f, 10.91f, 5f, 10f, 5f)
                curveToRelative(-0.91f, 0f, -1.55f, 0.29f, -1.96f, 0.72f)
                curveToRelative(-0.4f, 0.41f, -0.54f, 0.91f, -0.54f, 1.28f)
                curveToRelative(0f, 1.05f, 0.73f, 1.55f, 1.28f, 1.82f)
                lineToRelative(0.39f, 0.18f)
                horizontalLineToRelative(0.01f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 0.32f, 0.15f)
                verticalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -0.24f, -0.53f)
                curveToRelative(-0.11f, -0.1f, -0.24f, -0.18f, -0.35f, -0.23f)
                lineToRelative(-0.32f, -0.15f)
                lineToRelative(-0.02f, -0.01f)
                lineToRelative(-0.35f, -0.16f)
                curveTo(8.77f, 7.7f, 8.5f, 7.45f, 8.5f, 7f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.26f, -0.6f)
                curveToRelative(0.19f, -0.19f, 0.55f, -0.4f, 1.24f, -0.4f)
                reflectiveCurveToRelative(1.05f, 0.21f, 1.24f, 0.4f)
                close()
                moveTo(10f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
            }
        }.build()
        return _BookQuestionMarkRtl20!!
    }

@Suppress("ObjectPropertyName")
private var _BookQuestionMarkRtl20: ImageVector? = null
