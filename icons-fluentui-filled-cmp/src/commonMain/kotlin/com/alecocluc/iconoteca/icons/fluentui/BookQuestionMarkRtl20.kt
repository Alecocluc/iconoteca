package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookQuestionMarkRtl20: ImageVector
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
                moveToRelative(5.24f, 4.4f)
                curveToRelative(-0.19f, -0.19f, -0.55f, -0.4f, -1.24f, -0.4f)
                reflectiveCurveToRelative(-1.05f, 0.21f, -1.24f, 0.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, 0.6f)
                curveToRelative(0f, 0.45f, 0.27f, 0.7f, 0.72f, 0.92f)
                lineToRelative(0.35f, 0.16f)
                lineToRelative(0.02f, 0.01f)
                lineToRelative(0.32f, 0.15f)
                curveToRelative(0.1f, 0.05f, 0.24f, 0.12f, 0.35f, 0.23f)
                curveToRelative(0.11f, 0.1f, 0.24f, 0.28f, 0.24f, 0.53f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-0.85f)
                lineToRelative(-0.04f, -0.02f)
                arcTo(5.75f, 5.75f, 0f, false, false, 9.18f, 9f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -0.4f, -0.18f)
                curveTo(8.24f, 8.55f, 7.5f, 8.05f, 7.5f, 7f)
                curveToRelative(0f, -0.37f, 0.14f, -0.87f, 0.54f, -1.28f)
                curveTo(8.45f, 5.29f, 9.09f, 5f, 10f, 5f)
                curveToRelative(0.91f, 0f, 1.55f, 0.29f, 1.96f, 0.72f)
                curveToRelative(0.4f, 0.41f, 0.54f, 0.91f, 0.54f, 1.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, -0.6f)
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
