package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkCircleSquare24: ImageVector
    get() {
        if (_CheckmarkCircleSquare24 != null) {
            return _CheckmarkCircleSquare24!!
        }
        _CheckmarkCircleSquare24 = ImageVector.Builder(
            name = "CheckmarkCircleSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 8.5f)
                arcToRelative(6f, 6f, 0f, true, false, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(4.28f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3.47f, 3.47f)
                lineToRelative(-1.47f, -1.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(4f, -4f)
                close()
                moveToRelative(-8f, -9.06f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.47f, 1.47f)
                lineToRelative(3.47f, -3.47f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(9.75f, 20f)
                verticalLineToRelative(-3.1f)
                curveToRelative(0.52f, -0.07f, 1.02f, -0.19f, 1.5f, -0.35f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3.45f)
                curveToRelative(0.16f, -0.48f, 0.28f, -0.98f, 0.36f, -1.5f)
                horizontalLineTo(20f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7f)
                arcTo(3.25f, 3.25f, 0f, false, true, 9.75f, 20f)
                close()
            }
        }.build()
        return _CheckmarkCircleSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircleSquare24: ImageVector? = null
