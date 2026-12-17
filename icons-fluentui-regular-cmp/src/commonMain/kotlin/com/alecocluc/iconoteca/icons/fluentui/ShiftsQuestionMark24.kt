package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShiftsQuestionMark24: ImageVector
    get() {
        if (_ShiftsQuestionMark24 != null) {
            return _ShiftsQuestionMark24!!
        }
        _ShiftsQuestionMark24 = ImageVector.Builder(
            name = "ShiftsQuestionMark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 7.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5.77f)
                curveToRelative(0.3f, -0.46f, 0.53f, -0.97f, 0.7f, -1.5f)
                horizontalLineToRelative(5.07f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(5.06f)
                curveToRelative(-0.53f, 0.18f, -1.04f, 0.42f, -1.5f, 0.71f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(6.5f, 14f)
                curveToRelative(-1.05f, 0f, -1.86f, 0.82f, -1.85f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.01f)
                curveToRelative(0f, -0.58f, 0.36f, -0.95f, 0.85f, -0.95f)
                curveToRelative(0.47f, 0f, 0.85f, 0.4f, 0.85f, 0.95f)
                curveToRelative(0f, 0.23f, -0.07f, 0.4f, -0.31f, 0.68f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-0.27f, 0.3f)
                curveToRelative(-0.48f, 0.53f, -0.67f, 0.89f, -0.67f, 1.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveToRelative(0f, -0.23f, 0.08f, -0.4f, 0.32f, -0.7f)
                lineToRelative(0.1f, -0.1f)
                lineToRelative(0.27f, -0.3f)
                curveToRelative(0.48f, -0.53f, 0.66f, -0.88f, 0.66f, -1.45f)
                curveToRelative(0f, -1.1f, -0.82f, -1.95f, -1.85f, -1.95f)
                close()
                moveToRelative(5.25f, -8f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineTo(12f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineToRelative(-0.01f, -0.1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ShiftsQuestionMark24!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftsQuestionMark24: ImageVector? = null
