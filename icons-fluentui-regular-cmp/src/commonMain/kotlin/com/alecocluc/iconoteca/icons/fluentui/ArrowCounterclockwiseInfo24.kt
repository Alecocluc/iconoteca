package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwiseInfo24: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo24 != null) {
            return _ArrowCounterclockwiseInfo24!!
        }
        _ArrowCounterclockwiseInfo24 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.47f, 6.8f)
                curveToRelative(0.54f, 0.18f, 1.06f, 0.42f, 1.53f, 0.72f)
                verticalLineTo(12f)
                arcTo(9f, 9f, 0f, false, false, 6f, 5.3f)
                verticalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(6.9f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 5.1f, -2f)
                close()
                moveTo(4.5f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 6.8f, 7.47f)
                curveToRelative(0.18f, 0.54f, 0.42f, 1.06f, 0.72f, 1.53f)
                horizontalLineTo(12f)
                arcToRelative(9f, 9f, 0f, false, true, -8.9f, -10.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, -0.62f)
                curveToRelative(0.46f, 0f, 0.79f, 0.44f, 0.72f, 0.9f)
                curveToRelative(-0.05f, 0.35f, -0.08f, 0.72f, -0.08f, 1.1f)
                close()
                moveToRelative(7.5f, 5.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveToRelative(5.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -7.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo24: ImageVector? = null
